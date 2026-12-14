package com.autolux.showroom.controller;

import com.autolux.showroom.entity.Car;
import com.autolux.showroom.service.ShowroomService;
import java.util.List;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarApiController {

    private final ShowroomService showroomService;

    public CarApiController(ShowroomService showroomService) {
        this.showroomService = showroomService;
    }

    @GetMapping("/api/cars")
    public ResponseEntity<List<Car>> getAllCarsJson() {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore().mustRevalidate())
                .body(showroomService.findAllCarsWithGallery());
    }
}
