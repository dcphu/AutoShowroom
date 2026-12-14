package com.autolux.showroom.service;

import com.autolux.showroom.entity.*;
import com.autolux.showroom.repository.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShowroomService {

    private final CarRepository carRepository;
    private final CarImageRepository carImageRepository;
    private final CategoryRepository categoryRepository;
    private final BookingRepository bookingRepository;
    private final ContactRepository contactRepository;

    public ShowroomService(CarRepository carRepository,
                           CarImageRepository carImageRepository,
                           CategoryRepository categoryRepository,
                           BookingRepository bookingRepository,
                           ContactRepository contactRepository) {
        this.carRepository = carRepository;
        this.carImageRepository = carImageRepository;
        this.categoryRepository = categoryRepository;
        this.bookingRepository = bookingRepository;
        this.contactRepository = contactRepository;
    }

    public List<Category> findAllCategories() {
        return categoryRepository.findAllByOrderByIdAsc();
    }

    public List<Car> findAllCarsSummary() {
        return carRepository.findAllByOrderByIdDesc();
    }

    public List<Car> findAllCarsWithGallery() {
        List<Car> cars = carRepository.findAllByOrderByIdDesc();
        attachGalleryImages(cars);
        return cars;
    }

    public Page<Car> filterCarsPaged(String category, String keyword, int page, int pageSize) {
        String cleanCat = (category == null || category.isBlank()) ? "all" : category.trim();
        String cleanKw = (keyword == null) ? "" : keyword.trim();
        Integer numericId = parseNumericKeyword(cleanKw);
        String textKw = cleanKw.startsWith("#") ? cleanKw.substring(1).trim() : cleanKw;

        int safePage = Math.max(1, page);
        Page<Car> result = carRepository.filterPaged(cleanCat, textKw, numericId, PageRequest.of(safePage - 1, pageSize));
        if (result.getTotalPages() > 0 && safePage > result.getTotalPages()) {
            safePage = result.getTotalPages();
            result = carRepository.filterPaged(cleanCat, textKw, numericId, PageRequest.of(safePage - 1, pageSize));
        }
        attachGalleryImages(result.getContent());
        return result;
    }

    public Car findCarWithGallery(int id) {
        return carRepository.findById(id).map(car -> {
            List<String> imgs = new ArrayList<>();
            for (CarImage ci : carImageRepository.findByCarIdOrderBySortOrderAscIdAsc(car.getId())) {
                imgs.add(normalizeImagePath(ci.getImageUrl()));
            }
            car.setGalleryImages(imgs);
            return car;
        }).orElse(null);
    }

    public List<String> findDistinctBrands() {
        return carRepository.findDistinctBrands();
    }

    @Transactional
    public Car saveCar(Car car, List<String> galleryImages) {
        Car saved = carRepository.save(car);
        saveGalleryImages(saved.getId(), galleryImages);
        return saved;
    }

    @Transactional
    public void saveGalleryImages(Integer carId, List<String> galleryImages) {
        if (carId == null || carId <= 0) return;
        carImageRepository.deleteByCarId(carId);
        if (galleryImages == null || galleryImages.isEmpty()) return;
        int order = 1;
        List<CarImage> rows = new ArrayList<>();
        for (String img : galleryImages) {
            if (img != null && !img.isBlank()) {
                rows.add(new CarImage(carId, normalizeImagePath(img.trim()), order++));
            }
        }
        if (!rows.isEmpty()) {
            carImageRepository.saveAll(rows);
        }
    }

    @Transactional
    public boolean deleteCar(int id) {
        if (!carRepository.existsById(id)) {
            return false;
        }
        carImageRepository.deleteByCarId(id);
        carRepository.deleteById(id);
        return true;
    }

    public List<BookingRequest> findAllBookings() {
        return bookingRepository.findAllByOrderByIdDesc();
    }

    public BookingRequest findBooking(int id) {
        return bookingRepository.findById(id).orElse(null);
    }

    @Transactional
    public BookingRequest addBooking(String fullName, String phone, String email, int carId,
                                     String bookingDate, String bookingTime, String locationType, String notes) {
        Car car = carId > 0 ? carRepository.findById(carId).orElse(null) : null;
        BookingRequest booking = new BookingRequest();
        booking.setFullName(fullName);
        booking.setPhone(phone);
        booking.setEmail(email);
        booking.setCarId(car != null ? car.getId() : null);
        booking.setCarName(car != null ? car.getName() : "Tư vấn chọn xe");
        booking.setBookingDate(bookingDate != null && !bookingDate.isBlank() ? bookingDate.trim() : "Hôm nay");
        booking.setBookingTime(bookingTime != null && !bookingTime.isBlank() ? bookingTime.trim() : "Giờ hành chính");
        booking.setLocationType(locationType != null && !locationType.isBlank() ? locationType.trim() : "showroom");
        booking.setNotes(notes != null ? notes.trim() : "");
        booking.setStatus("Chờ xác nhận");
        return bookingRepository.save(booking);
    }

    @Transactional
    public boolean updateBookingStatus(int bookingId, String newStatus) {
        return bookingRepository.findById(bookingId).map(b -> {
            b.setStatus(newStatus);
            bookingRepository.save(b);
            return true;
        }).orElse(false);
    }

    public List<ContactMessage> findAllContacts() {
        return contactRepository.findAllByOrderByIdDesc();
    }

    public ContactMessage findContact(int id) {
        return contactRepository.findById(id).orElse(null);
    }

    @Transactional
    public ContactMessage addContact(String fullName, String phone, String email, String subject, String message) {
        ContactMessage msg = new ContactMessage();
        msg.setFullName(fullName);
        msg.setPhone(phone);
        msg.setEmail(email);
        msg.setSubject(subject != null && !subject.isBlank() ? subject.trim() : "Tư vấn mua xe");
        msg.setMessage(message != null ? message.trim() : "");
        msg.setStatus("Chưa phản hồi");
        return contactRepository.save(msg);
    }

    @Transactional
    public boolean replyContact(int contactId, String replyMessage, String staffName) {
        return contactRepository.findById(contactId).map(c -> {
            c.setReplyMessage(replyMessage);
            c.setRepliedBy(staffName);
            c.setRepliedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            c.setStatus("Đã phản hồi");
            contactRepository.save(c);
            return true;
        }).orElse(false);
    }

    private void attachGalleryImages(List<Car> cars) {
        if (cars == null || cars.isEmpty()) return;
        List<Integer> ids = cars.stream().map(Car::getId).filter(Objects::nonNull).toList();
        if (ids.isEmpty()) return;
        Map<Integer, List<String>> grouped = new HashMap<>();
        for (CarImage ci : carImageRepository.findByCarIdInOrderByCarIdAscSortOrderAscIdAsc(ids)) {
            grouped.computeIfAbsent(ci.getCarId(), k -> new ArrayList<>())
                    .add(normalizeImagePath(ci.getImageUrl()));
        }
        for (Car c : cars) {
            c.setGalleryImages(grouped.getOrDefault(c.getId(), Collections.emptyList()));
        }
    }

    private Integer parseNumericKeyword(String kw) {
        if (kw == null || kw.isBlank()) return null;
        String stripped = kw.startsWith("#") ? kw.substring(1).trim() : kw.trim();
        if (stripped.matches("\\d+")) {
            try {
                return Integer.parseInt(stripped);
            } catch (NumberFormatException ignored) {
            }
        }
        return null;
    }

    private String normalizeImagePath(String img) {
        if (img != null && img.startsWith("images/")) {
            return "assets/" + img;
        }
        return img;
    }
}
