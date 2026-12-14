package com.autolux.showroom.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public final class WebSecurityUtils {

    private static final SecureRandom RANDOM = new SecureRandom();

    private WebSecurityUtils() {
    }

    public static String sha256(String input) {
        if (input == null) return "";
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    public static boolean constantTimeEquals(String a, String b) {
        if (a == null || b == null) return false;
        return MessageDigest.isEqual(
                a.getBytes(StandardCharsets.UTF_8),
                b.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean verifyPassword(String rawPassword, String storedHash) {
        if (rawPassword == null || storedHash == null || storedHash.isBlank()) {
            return false;
        }
        String stored = storedHash.trim();
        if (stored.contains("$")) {
            String[] parts = stored.split("\\$", 2);
            if (parts.length == 2) {
                String saltedHash = sha256(parts[0] + rawPassword);
                return constantTimeEquals(saltedHash.toLowerCase(), parts[1].toLowerCase());
            }
        }
        return constantTimeEquals(sha256(rawPassword).toLowerCase(), stored.toLowerCase());
    }

    public static String generateCsrfToken() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
