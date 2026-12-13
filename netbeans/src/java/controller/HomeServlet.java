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
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "HomeServlet", urlPatterns = {"", "/home", "/index"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String category = request.getParameter("category");
        String keyword = request.getParameter("keyword");

        if ((category != null && !category.isEmpty() && !"all".equalsIgnoreCase(category))
                || (keyword != null && !keyword.trim().isEmpty())) {
            request.getRequestDispatcher("/search").forward(request, response);
            return;
        }

        CategoryDao categoryDao = Database.getCategoryDao();
        CarDao carDao = Database.getCarDao();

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
        int totalCars = carDao.countFilter("all", "");
        int totalPages = (int) Math.ceil((double) totalCars / pageSize);
        if (totalPages < 1) totalPages = 1;
        if (page > totalPages) page = totalPages;

        List<Car> pagedCars = carDao.filterPaged("all", "", page, pageSize);
        List<Car> allCars = carDao.findAllSummary();

        request.setAttribute("lstCategory", lstCategory);
        request.setAttribute("cars", pagedCars);
        request.setAttribute("allCars", allCars);
        request.setAttribute("totalCars", totalCars);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageSize", pageSize);
        request.setAttribute("selectedCategory", "all");
        request.setAttribute("keyword", "");

        HttpSession session = request.getSession();
        if (session.getAttribute("toastMessage") != null) {
            request.setAttribute("toastMessage", session.getAttribute("toastMessage"));
            request.setAttribute("toastType", session.getAttribute("toastType"));
            session.removeAttribute("toastMessage");
            session.removeAttribute("toastType");
        }

        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
