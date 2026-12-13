package data.impl;

import data.dao.CarDao;
import data.driver.MySQLDriver;
import model.Car;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CarImpl implements CarDao {

    private static volatile boolean galleryTableReady = false;

    private void ensureCarImagesTable(Connection con) {
        if (galleryTableReady || con == null) return;
        String ddl = "CREATE TABLE IF NOT EXISTS car_images ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "car_id INT NOT NULL, "
                + "image_url VARCHAR(500) NOT NULL, "
                + "sort_order INT DEFAULT 1, "
                + "CONSTRAINT fk_car_images_car FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE"
                + ")";
        try (Statement st = con.createStatement()) {
            st.execute(ddl);
            galleryTableReady = true;
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi tạo bảng car_images: " + e.getMessage());
        }
    }

    private String normalizeImagePath(String img) {
        if (img != null && img.startsWith("images/")) {
            return "assets/" + img;
        }
        return img;
    }

    private void attachGalleryImages(Connection con, List<Car> cars) {
        if (con == null || cars == null || cars.isEmpty()) return;
        ensureCarImagesTable(con);

        Map<Integer, Car> byId = new LinkedHashMap<>();
        StringBuilder placeholders = new StringBuilder();
        for (Car c : cars) {
            c.setGalleryImages(new ArrayList<>());
            byId.put(c.getId(), c);
            if (placeholders.length() > 0) placeholders.append(",");
            placeholders.append("?");
        }

        String sql = "SELECT car_id, image_url FROM car_images WHERE car_id IN (" + placeholders + ") ORDER BY sort_order ASC, id ASC";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            int idx = 1;
            for (Integer id : byId.keySet()) {
                ps.setInt(idx++, id);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Car target = byId.get(rs.getInt("car_id"));
                    if (target != null) {
                        target.getGalleryImages().add(normalizeImagePath(rs.getString("image_url")));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi attachGalleryImages: " + e.getMessage());
        }
    }

    private Car extractCar(ResultSet rs) throws Exception {
        String img = rs.getString("image_url");
        if (img != null && img.startsWith("images/")) {
            img = "assets/" + img;
        }
        return new Car(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("brand"),
            rs.getString("category"),
            rs.getLong("price"),
            rs.getLong("original_price"),
            rs.getString("engine"),
            rs.getString("power"),
            rs.getString("acceleration"),
            rs.getString("transmission"),
            rs.getString("top_speed"),
            rs.getString("range_or_fuel"),
            img,
            rs.getString("badge"),
            rs.getString("description"),
            rs.getBoolean("is_featured")
        );
    }

    @Override
    public List<Car> findAll() {
        List<Car> list = new ArrayList<>();
        String sql = "SELECT * FROM cars ORDER BY id DESC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return list;
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractCar(rs));
                }
            }
            attachGalleryImages(con, list);
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findAll từ MySQL: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Car> findAllSummary() {
        List<Car> list = new ArrayList<>();
        String sql = "SELECT id, name, price FROM cars ORDER BY id DESC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return list;
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Car c = new Car();
                    c.setId(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setPrice(rs.getLong("price"));
                    list.add(c);
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findAllSummary từ MySQL: " + e.getMessage());
        }
        return list;
    }

    @Override
    public Car find(int id) {
        String sql = "SELECT * FROM cars WHERE id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return null;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Car car = extractCar(rs);
                        List<Car> one = new ArrayList<>();
                        one.add(car);
                        attachGalleryImages(con, one);
                        return car;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi find id=" + id + ": " + e.getMessage());
        }
        return null;
    }

    private void buildFilterConditions(StringBuilder sql, List<Object> params,
            String category, String keyword) {
        if (category != null && !category.trim().isEmpty() && !category.equalsIgnoreCase("all")) {
            sql.append(" AND LOWER(category) = ?");
            params.add(category.trim().toLowerCase());
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            String cleanKw = keyword.trim().replaceAll("^#", "");
            sql.append(" AND (LOWER(name) LIKE ? OR LOWER(brand) LIKE ? OR CAST(id AS CHAR) LIKE ?)");
            String kw = "%" + cleanKw.toLowerCase() + "%";
            params.add(kw);
            params.add(kw);
            params.add(kw);
        }
    }

    private void bindParameters(PreparedStatement ps, List<Object> params) throws Exception {
        for (int i = 0; i < params.size(); i++) {
            Object param = params.get(i);
            if (param instanceof Integer) {
                ps.setInt(i + 1, (Integer) param);
            } else {
                ps.setString(i + 1, param.toString());
            }
        }
    }

    @Override
    public int countFilter(String category, String keyword) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM cars WHERE 1=1");
        List<Object> params = new ArrayList<>();
        buildFilterConditions(sql, params, category, keyword);

        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return 0;
            try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
                bindParameters(ps, params);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi countFilter từ MySQL: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public List<Car> filterPaged(String category, String keyword, int page, int pageSize) {
        List<Car> list = new ArrayList<>();
        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = data.utils.Constants.PAGE_SIZE;
        int offset = (page - 1) * pageSize;

        StringBuilder sql = new StringBuilder("SELECT * FROM cars WHERE 1=1");
        List<Object> params = new ArrayList<>();
        buildFilterConditions(sql, params, category, keyword);

        sql.append(" ORDER BY id DESC LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add(offset);

        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return list;
            try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
                bindParameters(ps, params);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(extractCar(rs));
                    }
                }
            }
            attachGalleryImages(con, list);
            return list;
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi filterPaged từ MySQL: " + e.getMessage());
            return list;
        }
    }

    @Override
    public List<Car> filter(String category, String keyword) {
        return filterPaged(category, keyword, 1, 1000);
    }

    @Override
    public boolean insert(Car car) {
        String sql = "INSERT INTO cars (name, brand, category, price, original_price, engine, power, acceleration, transmission, top_speed, range_or_fuel, image_url, badge, description, is_featured) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, car.getName());
                ps.setString(2, car.getBrand());
                ps.setString(3, car.getCategory());
                ps.setLong(4, car.getPrice());
                ps.setLong(5, car.getOriginalPrice());
                ps.setString(6, car.getEngine());
                ps.setString(7, car.getPower());
                ps.setString(8, car.getAcceleration());
                ps.setString(9, car.getTransmission());
                ps.setString(10, car.getTopSpeed());
                ps.setString(11, car.getRangeOrFuel());
                ps.setString(12, car.getImageUrl());
                ps.setString(13, car.getBadge());
                ps.setString(14, car.getDescription());
                ps.setBoolean(15, car.isFeatured());
                int affected = ps.executeUpdate();
                if (affected > 0) {
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (keys.next()) {
                            car.setId(keys.getInt(1));
                        }
                    }
                    return true;
                }
                return false;
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi insert: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Car car) {
        String sql = "UPDATE cars SET name=?, brand=?, category=?, price=?, original_price=?, engine=?, power=?, acceleration=?, transmission=?, top_speed=?, range_or_fuel=?, image_url=?, badge=?, description=?, is_featured=? WHERE id=?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, car.getName());
                ps.setString(2, car.getBrand());
                ps.setString(3, car.getCategory());
                ps.setLong(4, car.getPrice());
                ps.setLong(5, car.getOriginalPrice());
                ps.setString(6, car.getEngine());
                ps.setString(7, car.getPower());
                ps.setString(8, car.getAcceleration());
                ps.setString(9, car.getTransmission());
                ps.setString(10, car.getTopSpeed());
                ps.setString(11, car.getRangeOrFuel());
                ps.setString(12, car.getImageUrl());
                ps.setString(13, car.getBadge());
                ps.setString(14, car.getDescription());
                ps.setBoolean(15, car.isFeatured());
                ps.setInt(16, car.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM cars WHERE id = ?";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi delete: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<String> findDistinctBrands() {
        List<String> brands = new ArrayList<>();
        String sql = "SELECT DISTINCT brand FROM cars WHERE brand IS NOT NULL AND TRIM(brand) <> '' ORDER BY brand ASC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return brands;
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    brands.add(rs.getString("brand").trim());
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findDistinctBrands: " + e.getMessage());
        }
        return brands;
    }

    @Override
    public List<String> findGalleryImages(int carId) {
        List<String> images = new ArrayList<>();
        String sql = "SELECT image_url FROM car_images WHERE car_id = ? ORDER BY sort_order ASC, id ASC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return images;
            ensureCarImagesTable(con);
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, carId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        images.add(normalizeImagePath(rs.getString("image_url")));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findGalleryImages: " + e.getMessage());
        }
        return images;
    }

    @Override
    public void saveGalleryImages(int carId, List<String> images) {
        if (carId <= 0) return;
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return;
            ensureCarImagesTable(con);
            try (PreparedStatement del = con.prepareStatement("DELETE FROM car_images WHERE car_id = ?")) {
                del.setInt(1, carId);
                del.executeUpdate();
            }
            if (images == null || images.isEmpty()) return;
            String insertSql = "INSERT INTO car_images (car_id, image_url, sort_order) VALUES (?, ?, ?)";
            try (PreparedStatement ins = con.prepareStatement(insertSql)) {
                int order = 1;
                for (String img : images) {
                    if (img != null && !img.trim().isEmpty()) {
                        ins.setInt(1, carId);
                        ins.setString(2, img.trim());
                        ins.setInt(3, order++);
                        ins.addBatch();
                    }
                }
                ins.executeBatch();
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi saveGalleryImages: " + e.getMessage());
        }
    }
}
