package com.autolux.showroom.controller;

import com.autolux.showroom.entity.Car;
import com.autolux.showroom.entity.Category;
import com.autolux.showroom.service.ShowroomService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final ShowroomService showroomService;

    @Value("${autolux.page-size:6}")
    private int pageSize;

    public HomeController(ShowroomService showroomService) {
        this.showroomService = showroomService;
    }

    @GetMapping({"/", "/home", "/index"})
    public String home(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int page,
            Model model) {

        return renderCollection(category, keyword, page, model);
    }

    @GetMapping({"/search", "/filter"})
    public String search(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int page,
            Model model) {

        return renderCollection(category, keyword, page, model);
    }

    @GetMapping({"/car-detail", "/detail"})
    public String carDetail(@RequestParam(required = false) Integer id, Model model) {
        List<Car> allCars = showroomService.findAllCarsSummary();
        Car car = (id != null && id > 0) ? showroomService.findCarWithGallery(id) : null;
        if (car == null && !allCars.isEmpty()) {
            car = showroomService.findCarWithGallery(allCars.get(0).getId());
        }

        List<Car> relatedCars = new ArrayList<>();
        if (car != null) {
            for (Car c : allCars) {
                if (!c.getId().equals(car.getId())
                        && car.getCategory() != null
                        && car.getCategory().equalsIgnoreCase(c.getCategory())) {
                    relatedCars.add(c);
                    if (relatedCars.size() == 3) break;
                }
            }
            if (relatedCars.size() < 3) {
                for (Car c : allCars) {
                    if (!c.getId().equals(car.getId()) && relatedCars.stream().noneMatch(r -> r.getId().equals(c.getId()))) {
                        relatedCars.add(c);
                        if (relatedCars.size() == 3) break;
                    }
                }
            }
            filterExistingGalleryImages(car);
        }

        model.addAttribute("car", car);
        model.addAttribute("relatedCars", relatedCars);
        return "detail";
    }

    private String renderCollection(String category, String keyword, int page, Model model) {
        String selectedCat = (category == null || category.isBlank()) ? "all" : category.trim();
        String kw = (keyword == null) ? "" : keyword.trim();

        Page<Car> paged = showroomService.filterCarsPaged(selectedCat, kw, Math.max(1, page), pageSize);
        List<Category> lstCategory = showroomService.findAllCategories();
        List<Car> allCars = showroomService.findAllCarsSummary();

        int totalPages = Math.max(1, paged.getTotalPages());
        int currentPage = Math.min(Math.max(1, page), totalPages);

        model.addAttribute("lstCategory", lstCategory);
        model.addAttribute("cars", paged.getContent());
        model.addAttribute("allCars", allCars);
        model.addAttribute("totalCars", paged.getTotalElements());
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("selectedCategory", selectedCat);
        model.addAttribute("keyword", kw);
        return "home";
    }

    private void filterExistingGalleryImages(Car car) {
        List<String> valid = new ArrayList<>();
        for (String img : car.getGalleryImages()) {
            if (img == null || img.isBlank()) continue;
            if (img.startsWith("http://") || img.startsWith("https://")) {
                valid.add(img);
            } else {
                String clean = img.replaceFirst("^[./]+", "");
                if (new ClassPathResource("static/" + clean).exists()) {
                    valid.add(clean);
                }
            }
        }
        car.setGalleryImages(valid);
    }
}
