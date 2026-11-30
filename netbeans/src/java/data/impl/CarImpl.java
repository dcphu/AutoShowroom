package data.impl;

import data.dao.CarDao;
import data.driver.MySQLDriver;
import model.Car;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Lớp CarImpl kết nối MySQL Database để lấy danh sách và lọc xe theo tiêu chuẩn MVC.
 * Dữ liệu xe được quản lý 100% từ bảng `cars` trong Cơ sở dữ liệu.
 * @author Phu
 */
public class CarImpl implements CarDao {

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
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findAll từ MySQL: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Car> findFeatured() {
        List<Car> list = new ArrayList<>();
        String sql = "SELECT * FROM cars WHERE is_featured = TRUE ORDER BY id ASC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con == null) return list;
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractCar(rs));
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi findFeatured từ MySQL: " + e.getMessage());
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
                        return extractCar(rs);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi find id=" + id + ": " + e.getMessage());
        }
        return null;
    }

    private void buildFilterConditions(StringBuilder sql, List<Object> params,
            String category, String brand, String keyword, String priceRange) {
        if (category != null && !category.trim().isEmpty() && !category.equalsIgnoreCase("all")) {
            sql.append(" AND LOWER(category) = ?");
            params.add(category.trim().toLowerCase());
        }

        if (brand != null && !brand.trim().isEmpty() && !brand.equalsIgnoreCase("all")) {
            sql.append(" AND LOWER(brand) = ?");
            params.add(brand.trim().toLowerCase());
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            String cleanKw = keyword.trim().replaceAll("^#", "");
            sql.append(" AND (LOWER(name) LIKE ? OR LOWER(brand) LIKE ? OR LOWER(description) LIKE ? OR CAST(id AS CHAR) LIKE ?)");
            String kw = "%" + cleanKw.toLowerCase() + "%";
            params.add(kw);
            params.add(kw);
            params.add(kw);
            params.add(kw);
        }

        if (priceRange != null && !priceRange.trim().isEmpty() && !priceRange.equalsIgnoreCase("all")) {
            switch (priceRange) {
                case "under3b":
                    sql.append(" AND price < ?");
                    params.add(3000000000L);
                    break;
                case "3b-7b":
                    sql.append(" AND price >= ? AND price <= ?");
                    params.add(3000000000L);
                    params.add(7000000000L);
                    break;
                case "7b-11b":
                    sql.append(" AND price > ? AND price <= ?");
                    params.add(7000000000L);
                    params.add(11000000000L);
                    break;
                case "above11b":
                    sql.append(" AND price > ?");
                    params.add(11000000000L);
                    break;
            }
        }
    }

    private void bindParameters(PreparedStatement ps, List<Object> params) throws Exception {
        for (int i = 0; i < params.size(); i++) {
            Object param = params.get(i);
            if (param instanceof Long) {
                ps.setLong(i + 1, (Long) param);
            } else if (param instanceof Integer) {
                ps.setInt(i + 1, (Integer) param);
            } else {
                ps.setString(i + 1, param.toString());
            }
        }
    }

    @Override
    public int countFilter(String category, String brand, String keyword, String priceRange) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM cars WHERE 1=1");
        List<Object> params = new ArrayList<>();
        buildFilterConditions(sql, params, category, brand, keyword, priceRange);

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
    public List<Car> filterPaged(String category, String brand, String keyword, String priceRange, int page, int pageSize) {
        List<Car> list = new ArrayList<>();
        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = data.utils.Constants.PAGE_SIZE;
        int offset = (page - 1) * pageSize;

        StringBuilder sql = new StringBuilder("SELECT * FROM cars WHERE 1=1");
        List<Object> params = new ArrayList<>();
        buildFilterConditions(sql, params, category, brand, keyword, priceRange);

        // Sắp xếp xe mới nhất (ID lớn nhất / mới nhập về) lên đầu trang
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
            return list;
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi filterPaged từ MySQL: " + e.getMessage());
            return list;
        }
    }

    @Override
    public List<Car> filter(String category, String brand, String keyword, String priceRange) {
        return filterPaged(category, brand, keyword, priceRange, 1, 1000);
    }

    @Override
    public List<String> getBrands() {
        List<String> brands = new ArrayList<>();
        String sql = "SELECT DISTINCT brand FROM cars WHERE brand IS NOT NULL AND brand != '' ORDER BY brand ASC";
        try (Connection con = MySQLDriver.getConnection()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        brands.add(rs.getString("brand"));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[CarImpl] Lỗi getBrands từ MySQL: " + e.getMessage());
        }
        if (brands.isEmpty()) {
            brands = Arrays.asList("Mercedes-Benz", "Porsche", "BMW", "Audi", "VinFast", "Lexus", "Land Rover", "Ferrari", "Lamborghini", "Rolls-Royce", "Bentley", "Maserati");
        }
        return brands;
    }

    @Override
    public boolean insert(Car car) {
        String sql = "INSERT INTO cars (name, brand, category, price, original_price, engine, power, acceleration, transmission, top_speed, range_or_fuel, image_url, badge, description, is_featured) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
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
                return ps.executeUpdate() > 0;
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
}
