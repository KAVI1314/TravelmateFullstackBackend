package com.example.TravelMate.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RestController;
import com.example.TravelMate.entity.Guide;
import com.example.TravelMate.service.JwtService;
import com.example.TravelMate.service.GuideService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class GuideController {
    private final GuideService service;

    GuideController(GuideService service, PasswordEncoder encoder, JwtService jwtService){
        this.service = service;
    }

    @PostMapping("/addGuide")
    public ResponseEntity<Guide> onboardGuide(@RequestBody Guide guide){
        return ResponseEntity.ok(service.onboardGuide(guide));
    }
    
    @GetMapping("/fetchAllGuides")
    public List<Guide> browseGuides(){
        return service.browseGuides();
    }
    
    @GetMapping("/guide/{id}")
    public Guide findGuide(@PathVariable Long id){
        return service.findGuide(id);
    }

    @PutMapping("/updateGuide/{id}")
    public String updateGuideProfile(@PathVariable Long id, @RequestBody Guide g) {
        return service.updateGuideProfile(id, g);
    }
    
    @DeleteMapping("/deleteGuide/{id}")
    public String deactivateGuide(@PathVariable Long id){
        return service.deactivateGuide(id);
    }
    
}
