package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.TravelPackage;
import com.example.TravelMate.service.TravelPackageService;

@RestController
@RequestMapping("/travel-packages")
public class TravelPackageController {

    @Autowired
    private TravelPackageService travelPackageService;

    @GetMapping
    public List<TravelPackage> explorePackages() {
        return travelPackageService.explorePackages();
    }

    @GetMapping("/{id}")
    public TravelPackage findPackage(@PathVariable Long id) {
        return travelPackageService.findPackage(id);
    }

    @PostMapping
    public TravelPackage publishPackage(@Valid @RequestBody TravelPackage travelPackage) {
        return travelPackageService.publishPackage(travelPackage);
    }

    @PutMapping("/{id}")
    public TravelPackage modifyPackage(@PathVariable Long id,
            @Valid @RequestBody TravelPackage travelPackage) {
        return travelPackageService.modifyPackage(id, travelPackage);
    }

    @DeleteMapping("/{id}")
    public String archivePackage(@PathVariable Long id) {
        travelPackageService.archivePackage(id);
        return "Travel Package deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}
