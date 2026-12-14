package com.autolux.showroom;

import java.awt.Desktop;
import java.awt.GraphicsEnvironment;
import java.net.URI;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.web.context.WebServerApplicationContext;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class AutoShowroomApplication {

    private static final Logger log = LoggerFactory.getLogger(AutoShowroomApplication.class);

    @Value("${autolux.open-browser:true}")
    private boolean openBrowser;

    public static void main(String[] args) {
        SpringApplication.run(AutoShowroomApplication.class, args);
    }

    /**
     * Automatically opens the showroom in the default browser once the embedded web server is ready.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(ApplicationReadyEvent event) {
        if (!openBrowser || !(event.getApplicationContext() instanceof WebServerApplicationContext webContext)) {
            return;
        }
        int port = webContext.getWebServer().getPort();
        String url = "http://localhost:" + port + "/";
        log.info("AutoLux Showroom is running at {}", url);
        launchBrowser(url);
    }

    private void launchBrowser(String url) {
        try {
            if (!GraphicsEnvironment.isHeadless() && Desktop.isDesktopSupported()
                    && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(URI.create(url));
                return;
            }
            String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            if (os.contains("win")) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url).start();
            } else if (os.contains("mac")) {
                new ProcessBuilder("open", url).start();
            } else {
                new ProcessBuilder("xdg-open", url).start();
            }
        } catch (Exception ex) {
            log.debug("Could not auto-open browser for {}: {}", url, ex.getMessage());
        }
    }
}
