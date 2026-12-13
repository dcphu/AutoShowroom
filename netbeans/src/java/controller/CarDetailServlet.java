package controller;

import data.dao.CarDao;
import data.dao.Database;
import model.Car;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CarDetailServlet", urlPatterns = {"/car-detail", "/detail"})
public class CarDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String idStr = request.getParameter("id");
        CarDao carDao = Database.getCarDao();

        Car car = null;
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                int carId = Integer.parseInt(idStr.trim());
                car = carDao.find(carId);
            } catch (NumberFormatException e) {
                car = null;
            }
        }

        List<Car> allCars = carDao.findAll();
        if (car == null && !allCars.isEmpty()) {
            car = allCars.get(0);
        }

        List<Car> relatedCars = new ArrayList<>();
        if (car != null) {
            for (Car c : allCars) {
                if (c.getId() != car.getId()
                        && car.getCategory() != null
                        && car.getCategory().equalsIgnoreCase(c.getCategory())) {
                    relatedCars.add(c);
                    if (relatedCars.size() == 3) break;
                }
            }
            if (relatedCars.size() < 3) {
                for (Car c : allCars) {
                    if (c.getId() != car.getId() && !relatedCars.contains(c)) {
                        relatedCars.add(c);
                        if (relatedCars.size() == 3) break;
                    }
                }
            }
        }

        if (car != null) {
            filterExistingGalleryImages(car);
        }

        request.setAttribute("car", car);
        request.setAttribute("relatedCars", relatedCars);

        request.getRequestDispatcher("/views/detail.jsp").forward(request, response);
    }

    private void filterExistingGalleryImages(Car car) {
        List<String> valid = new ArrayList<>();
        String realRoot = getServletContext().getRealPath("/");
        for (String img : car.getGalleryImages()) {
            if (img == null || img.trim().isEmpty()) continue;
            if (img.startsWith("http://") || img.startsWith("https://")) {
                valid.add(img);
            } else if (realRoot != null) {
                File f = new File(realRoot, img.replace('/', File.separatorChar));
                if (f.isFile()) {
                    valid.add(img);
                }
            }
        }
        car.setGalleryImages(valid);
    }
}
