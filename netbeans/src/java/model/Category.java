package model;

import java.io.Serializable;

public class Category implements Serializable {

    private int id;
    private String name;
    private String slug;
    private String icon;

    public Category() {
    }

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
        this.slug = name != null ? name.toLowerCase().replace(" ", "-") : "";
        this.icon = "fa-solid fa-car";
    }

    public Category(int id, String name, String slug, String icon) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.icon = icon;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getCategoryId() {
        return id;
    }

    public String getCategoryName() {
        return name;
    }
}
