package controller;

import data.dao.CarDao;
import data.dao.CategoryDao;
import data.dao.Database;
import data.utils.Constants;
import model.Car;
import model.Category;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Controller chuyên biệt xử lý tìm kiếm và lọc danh mục xe hơi
 * Nhận request từ /search hoặc /filter và hiển thị kết quả về views/home.jsp
 * @author Phu
 */
@WebServlet(name = "SearchServlet", urlPatterns = {"/search", "/filter"})
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        CategoryDao categoryDao = Database.getCategoryDao();
        CarDao carDao = Database.getCarDao();

        String category = request.getParameter("category");
        String brand = request.getParameter("brand");
        String keyword = request.getParameter("keyword");
        String priceRange = request.getParameter("priceRange");

        // Xử lý phân trang kết quả tìm kiếm/lọc: Mặc định trang 1, số xe/trang cấu hình tại Constants.PAGE_SIZE
        int page = 1;
        int pageSize = Constants.PAGE_SIZE;
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.trim().isEmpty()) {
            try {
                page = Integer.parseInt(pageParam.trim());
                if (page < 1) page = 1;
            } catch (Exception ignored) {}
        }

        List<Category> lstCategory = categoryDao.findAll();
        int totalCars = carDao.countFilter(category, brand, keyword, priceRange);
        int totalPages = (int) Math.ceil((double) totalCars / pageSize);
        if (totalPages < 1) totalPages = 1;
        if (page > totalPages) page = totalPages;

        List<Car> filteredCars = carDao.filterPaged(category, brand, keyword, priceRange, page, pageSize);
        List<Car> allCars = carDao.findAll();
        List<Car> featuredCars = carDao.findFeatured();
        List<String> brands = carDao.getBrands();

        request.setAttribute("lstCategory", lstCategory);
        request.setAttribute("categories", lstCategory);
        request.setAttribute("cars", filteredCars);
        request.setAttribute("allCars", allCars);
        request.setAttribute("totalCars", totalCars);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("featuredCars", featuredCars);
        request.setAttribute("brands", brands);
        request.setAttribute("selectedCategory", category != null ? category : "all");
        request.setAttribute("selectedBrand", brand != null ? brand : "all");
        request.setAttribute("selectedPriceRange", priceRange != null ? priceRange : "all");
        request.setAttribute("keyword", keyword != null ? keyword : "");

        // Hiển thị kết quả tìm kiếm ra giao diện home.jsp
        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
