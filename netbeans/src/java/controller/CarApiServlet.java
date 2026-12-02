package controller;

import data.dao.CarDao;
import data.dao.Database;
import model.Car;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * JSON API trả về danh sách xe trực tiếp từ MySQL cho Chatbot AI Concierge
 * @author Phu
 */
@WebServlet(name = "CarApiServlet", urlPatterns = {"/api/cars"})
public class CarApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        CarDao carDao = Database.getCarDao();
        List<Car> cars = carDao.findAll();

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < cars.size(); i++) {
            Car c = cars.get(i);
            if (i > 0) sb.append(",");
            sb.append("{");
            sb.append("\"id\":").append(c.getId()).append(",");
            sb.append("\"name\":").append(jsonStr(c.getName())).append(",");
            sb.append("\"brand\":").append(jsonStr(c.getBrand())).append(",");
            sb.append("\"category\":").append(jsonStr(c.getCategory())).append(",");
            sb.append("\"price\":").append(c.getPrice()).append(",");
            sb.append("\"originalPrice\":").append(c.getOriginalPrice()).append(",");
            sb.append("\"engine\":").append(jsonStr(c.getEngine())).append(",");
            sb.append("\"power\":").append(jsonStr(c.getPower())).append(",");
            sb.append("\"acceleration\":").append(jsonStr(c.getAcceleration())).append(",");
            sb.append("\"transmission\":").append(jsonStr(c.getTransmission())).append(",");
            sb.append("\"topSpeed\":").append(jsonStr(c.getTopSpeed())).append(",");
            sb.append("\"rangeOrFuel\":").append(jsonStr(c.getRangeOrFuel())).append(",");
            sb.append("\"imageUrl\":").append(jsonStr(c.getImageUrl())).append(",");
            sb.append("\"badge\":").append(jsonStr(c.getBadge())).append(",");
            sb.append("\"description\":").append(jsonStr(c.getDescription())).append(",");
            sb.append("\"isFeatured\":").append(c.isFeatured());
            sb.append("}");
        }
        sb.append("]");

        try (PrintWriter out = response.getWriter()) {
            out.print(sb.toString());
            out.flush();
        }
    }

    private String jsonStr(String s) {
        if (s == null) return "\"\"";
        StringBuilder out = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
                case '"': out.append("\\\""); break;
                case '\\': out.append("\\\\"); break;
                case '\b': out.append("\\b"); break;
                case '\f': out.append("\\f"); break;
                case '\n': out.append("\\n"); break;
                case '\r': out.append("\\r"); break;
                case '\t': out.append("\\t"); break;
                default: out.append(ch);
            }
        }
        out.append("\"");
        return out.toString();
    }
}
