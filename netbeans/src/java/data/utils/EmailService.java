package data.utils;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import model.BookingRequest;
import model.ContactMessage;

public class EmailService {

    public static class SendResult {
        public final boolean sent;
        public final String errorMessage;

        public SendResult(boolean sent, String errorMessage) {
            this.sent = sent;
            this.errorMessage = errorMessage;
        }
    }

    private static Properties loadMailProperties() {
        Properties fileProps = new Properties();
        File userHomeConfig = new File(System.getProperty("user.home"), ".autolux-mail.properties");
        if (userHomeConfig.isFile()) {
            try (InputStream is = new FileInputStream(userHomeConfig)) {
                fileProps.load(new InputStreamReader(is, StandardCharsets.UTF_8));
                return fileProps;
            } catch (Exception ignored) {}
        }
        try (InputStream is = EmailService.class.getClassLoader().getResourceAsStream("mail.properties")) {
            if (is != null) {
                fileProps.load(new InputStreamReader(is, StandardCharsets.UTF_8));
            }
        } catch (Exception ignored) {}
        return fileProps;
    }

    private static String resolveConfig(Properties fileProps, String propKey, String constantVal, String envKey) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.trim().isEmpty()) {
            return envVal.trim();
        }
        String fileVal = fileProps.getProperty(propKey);
        if (fileVal != null && !fileVal.trim().isEmpty()) {
            return fileVal.trim();
        }
        return (constantVal != null) ? constantVal.trim() : "";
    }

    private static String escapeHtml(String input) {
        if (input == null) {
            return "";
        }
        return input.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private static String wrapEmailLayout(String title, String bodyHtml) {
        return "<div style=\"font-family:Arial,Helvetica,sans-serif;max-width:620px;margin:0 auto;border:1px solid #e2e8f0;border-radius:10px;overflow:hidden;background:#ffffff;\">"
                + "<div style=\"background:#0f172a;padding:20px 24px;color:#ffffff;\">"
                + "<div style=\"font-size:18px;font-weight:bold;letter-spacing:1px;color:#f59e0b;\">" + escapeHtml(Constants.BRAND_NAME) + "</div>"
                + "<div style=\"font-size:14px;color:#cbd5e1;margin-top:4px;\">" + escapeHtml(title) + "</div>"
                + "</div>"
                + "<div style=\"padding:24px;color:#1e293b;font-size:14px;line-height:1.6;\">"
                + bodyHtml
                + "</div>"
                + "<div style=\"background:#f8fafc;padding:14px 24px;border-top:1px solid #e2e8f0;font-size:12px;color:#64748b;\">"
                + "Hotline hỗ trợ: <strong>" + escapeHtml(Constants.HOTLINE) + "</strong> | Email: " + escapeHtml(Constants.EMAIL)
                + "<br>" + escapeHtml(Constants.ADDRESS_HN)
                + "</div>"
                + "</div>";
    }

    public static SendResult sendHtmlEmail(String toEmail, String subject, String htmlBody) {
        if (toEmail == null || toEmail.trim().isEmpty() || !toEmail.contains("@")) {
            return new SendResult(false, "Khách hàng không cung cấp email hợp lệ");
        }

        Properties mailFileProps = loadMailProperties();
        String senderEmail = resolveConfig(mailFileProps, "smtp.email", "", "AUTOLUX_SMTP_EMAIL");
        String senderPassword = resolveConfig(mailFileProps, "smtp.password", "", "AUTOLUX_SMTP_PASSWORD").replaceAll("\\s+", "");
        if (senderEmail.isEmpty() || senderPassword.isEmpty()) {
            return new SendResult(false, "Chưa cấu hình SMTP trong ~/.autolux-mail.properties hoặc biến môi trường");
        }

        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", resolveConfig(mailFileProps, "smtp.host", "smtp.gmail.com", "AUTOLUX_SMTP_HOST"));
            props.put("mail.smtp.port", resolveConfig(mailFileProps, "smtp.port", "587", "AUTOLUX_SMTP_PORT"));
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.ssl.protocols", "TLSv1.2 TLSv1.3");
            props.put("mail.smtp.connectiontimeout", "5000");
            props.put("mail.smtp.timeout", "5000");
            props.put("mail.smtp.writetimeout", "5000");

            Session mailSession = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(senderEmail, senderPassword);
                }
            });

            MimeMessage message = new MimeMessage(mailSession);
            message.setFrom(new InternetAddress(senderEmail, Constants.BRAND_NAME, "UTF-8"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail.trim()));
            message.setSubject(subject, "UTF-8");
            message.setContent(htmlBody, "text/html; charset=UTF-8");

            Transport.send(message);
            return new SendResult(true, null);
        } catch (Exception e) {
            System.err.println("[EmailService] Lỗi gửi email tới " + toEmail + ": " + e.getMessage());
            return new SendResult(false, e.getMessage());
        }
    }

    public static SendResult sendBookingStatusEmail(BookingRequest booking, String newStatus) {
        if (booking == null) {
            return new SendResult(false, "Không tìm thấy thông tin lịch hẹn");
        }
        String locationLabel = "home".equalsIgnoreCase(booking.getLocationType())
                ? "Giao xe tận nhà"
                : "Tại Showroom Starline Motors";
        String statusNote;
        if ("Đã xác nhận".equalsIgnoreCase(newStatus)) {
            statusNote = "Lịch hẹn lái thử của quý khách đã được showroom <strong>xác nhận</strong>. Chuyên viên sẽ liên hệ trước giờ hẹn để chuẩn bị xe chu đáo nhất.";
        } else if ("Hoàn tất".equalsIgnoreCase(newStatus)) {
            statusNote = "Buổi lái thử của quý khách đã <strong>hoàn tất</strong>. Cảm ơn quý khách đã tin tưởng trải nghiệm dịch vụ tại Starline Motors.";
        } else if ("Đã hủy".equalsIgnoreCase(newStatus)) {
            statusNote = "Lịch hẹn lái thử này hiện đã chuyển sang trạng thái <strong>Đã hủy</strong>. Nếu quý khách muốn đặt lại khung giờ khác, vui lòng liên hệ hotline " + Constants.HOTLINE + ".";
        } else {
            statusNote = "Trạng thái lịch hẹn lái thử của quý khách vừa được cập nhật thành: <strong>" + escapeHtml(newStatus) + "</strong>.";
        }

        String subject = "[" + Constants.BRAND_NAME + "] Cập nhật lịch lái thử #" + booking.getId() + " - " + newStatus;
        String body = "<p>Kính chào <strong>" + escapeHtml(booking.getFullName()) + "</strong>,</p>"
                + "<p>" + statusNote + "</p>"
                + "<table style=\"width:100%;border-collapse:collapse;margin:16px 0;background:#f8fafc;border:1px solid #e2e8f0;\">"
                + "<tr><td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;color:#64748b;\">Mã đăng ký</td>"
                + "<td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;font-weight:bold;\">#" + booking.getId() + "</td></tr>"
                + "<tr><td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;color:#64748b;\">Mẫu xe</td>"
                + "<td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;font-weight:bold;\">" + escapeHtml(booking.getCarName()) + "</td></tr>"
                + "<tr><td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;color:#64748b;\">Ngày &amp; giờ hẹn</td>"
                + "<td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;\">" + escapeHtml(booking.getBookingDate()) + " | " + escapeHtml(booking.getBookingTime()) + "</td></tr>"
                + "<tr><td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;color:#64748b;\">Địa điểm</td>"
                + "<td style=\"padding:8px 12px;border-bottom:1px solid #e2e8f0;\">" + escapeHtml(locationLabel) + "</td></tr>"
                + "<tr><td style=\"padding:8px 12px;color:#64748b;\">Trạng thái mới</td>"
                + "<td style=\"padding:8px 12px;font-weight:bold;color:#b45309;\">" + escapeHtml(newStatus) + "</td></tr>"
                + "</table>"
                + "<p style=\"margin-bottom:0;\">Trân trọng,<br><strong>Đội ngũ " + escapeHtml(Constants.BRAND_NAME) + "</strong></p>";

        return sendHtmlEmail(booking.getEmail(), subject, wrapEmailLayout("Thông Báo Lịch Hẹn Lái Thử", body));
    }

    public static SendResult sendContactReplyEmail(ContactMessage contact, String replyMessage, String staffName) {
        if (contact == null) {
            return new SendResult(false, "Không tìm thấy thông tin tin nhắn tư vấn");
        }
        String subject = "[" + Constants.BRAND_NAME + "] Phản hồi tư vấn: "
                + (contact.getSubject() != null && !contact.getSubject().trim().isEmpty() ? contact.getSubject().trim() : "#" + contact.getId());

        String body = "<p>Kính chào <strong>" + escapeHtml(contact.getFullName()) + "</strong>,</p>"
                + "<p>Cảm ơn quý khách đã gửi yêu cầu tư vấn tới <strong>" + escapeHtml(Constants.BRAND_NAME) + "</strong>. "
                + "Chuyên viên <strong>" + escapeHtml(staffName) + "</strong> xin phản hồi tới quý khách như sau:</p>"
                + "<div style=\"background:#fffbeb;border-left:4px solid #f59e0b;padding:14px 16px;margin:14px 0;white-space:pre-line;\">"
                + escapeHtml(replyMessage)
                + "</div>"
                + "<div style=\"background:#f8fafc;border:1px solid #e2e8f0;padding:12px 14px;border-radius:6px;margin-top:16px;\">"
                + "<div style=\"font-size:12px;color:#64748b;margin-bottom:4px;\">Nội dung quý khách đã gửi (#" + contact.getId() + "):</div>"
                + "<div style=\"font-style:italic;color:#475569;\">" + escapeHtml(contact.getMessage()) + "</div>"
                + "</div>"
                + "<p style=\"margin-top:16px;margin-bottom:0;\">Trân trọng,<br><strong>" + escapeHtml(staffName) + " - " + escapeHtml(Constants.BRAND_NAME) + "</strong></p>";

        return sendHtmlEmail(contact.getEmail(), subject, wrapEmailLayout("Phản Hồi Tư Vấn Khách Hàng", body));
    }
}
