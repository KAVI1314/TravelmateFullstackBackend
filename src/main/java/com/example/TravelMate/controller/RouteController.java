package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.TravelMate.entity.Route;
import com.example.TravelMate.service.RouteService;

@RestController
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;


    @GetMapping
    public List<Route> listRoutes() {
        return routeService.listRoutes();
    }

    @GetMapping("/{id}")
    public Route findRoute(@PathVariable Long id) {
        return routeService.findRoute(id);
    }

    @PostMapping
    public Route plotRoute(@Valid @RequestBody Route route) {
        return routeService.plotRoute(route);
    }

    @PutMapping("/{id}")
    public Route reroute(@PathVariable Long id,
            @Valid @RequestBody Route route) {
        return routeService.reroute(id, route);
    }

    @DeleteMapping("/{id}")
    public String removeRoute(@PathVariable Long id) {
        routeService.removeRoute(id);
        return "Route deleted successfully";
    }

    @GetMapping("/crsf")
    public CsrfToken crsf(CsrfToken token) {
        return token;
    }
}
