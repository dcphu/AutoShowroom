package com.autolux.showroom.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 120)
    private String brand;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false)
    private long price;

    @Column(name = "original_price")
    private long originalPrice;

    private String engine;
    private String power;
    private String acceleration;
    private String transmission;

    @Column(name = "top_speed", length = 100)
    private String topSpeed;

    @Column(name = "range_or_fuel", length = 180)
    private String rangeOrFuel;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    @Column(length = 100)
    private String badge;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_featured")
    @JsonProperty("isFeatured")
    private boolean featured;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Transient
    private List<String> galleryImages = new ArrayList<>();

    public Car() {
    }

    public Car(String name, String brand, String category, long price, long originalPrice,
               String engine, String power, String acceleration, String transmission,
               String topSpeed, String rangeOrFuel, String imageUrl, String badge,
               String description, boolean featured) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.originalPrice = originalPrice;
        this.engine = engine;
        this.power = power;
        this.acceleration = acceleration;
        this.transmission = transmission;
        this.topSpeed = topSpeed;
        this.rangeOrFuel = rangeOrFuel;
        this.imageUrl = imageUrl;
        this.badge = badge;
        this.description = description;
        this.featured = featured;
    }

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }
    public long getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(long originalPrice) { this.originalPrice = originalPrice; }
    public String getEngine() { return engine; }
    public void setEngine(String engine) { this.engine = engine; }
    public String getPower() { return power; }
    public void setPower(String power) { this.power = power; }
    public String getAcceleration() { return acceleration; }
    public void setAcceleration(String acceleration) { this.acceleration = acceleration; }
    public String getTransmission() { return transmission; }
    public void setTransmission(String transmission) { this.transmission = transmission; }
    public String getTopSpeed() { return topSpeed; }
    public void setTopSpeed(String topSpeed) { this.topSpeed = topSpeed; }
    public String getRangeOrFuel() { return rangeOrFuel; }
    public void setRangeOrFuel(String rangeOrFuel) { this.rangeOrFuel = rangeOrFuel; }

    public String getImageUrl() {
        if (imageUrl != null && imageUrl.startsWith("images/")) {
            return "assets/" + imageUrl;
        }
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<String> getGalleryImages() { return galleryImages; }
    public void setGalleryImages(List<String> galleryImages) {
        this.galleryImages = (galleryImages != null) ? galleryImages : new ArrayList<>();
    }

    public String getFormattedPrice() {
        NumberFormat currencyFormatter = NumberFormat.getInstance(Locale.forLanguageTag("vi-VN"));
        return currencyFormatter.format(this.price) + " đ";
    }

    public String getFormattedOriginalPrice() {
        if (this.originalPrice <= 0) return "";
        NumberFormat currencyFormatter = NumberFormat.getInstance(Locale.forLanguageTag("vi-VN"));
        return currencyFormatter.format(this.originalPrice) + " đ";
    }
}
