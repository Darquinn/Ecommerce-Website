package com.example.shopapp.controllers;

import com.example.shopapp.models.Category;
import com.example.shopapp.services.category.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.util.List;

@RestController
@RequestMapping("${api.prefix}/healthcheck")
@AllArgsConstructor
public class HealthCheckController {
    private final CategoryService categoryService;
    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        try{
            List<Category> categories = categoryService.getAllCategories();
            String computerName = InetAddress.getLocalHost().getHostName();
            return ResponseEntity.ok(computerName + " is up and running");
        }catch (Exception e){
            return ResponseEntity.badRequest().body("failed to get health check");
        }
    }
}
