package com.example.TravelMate.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.Guide;
import com.example.TravelMate.exception.GuideNotFoundException;
import com.example.TravelMate.repository.GuideRepo;

@Service
public class GuideService {

    @Autowired
    GuideRepo repo;

    public Guide onboardGuide(Guide guide) {
        return repo.save(guide);
    }

    public List<Guide> browseGuides() {
       return repo.findAll();
    }

    public Guide findGuide(Long id) {
       return repo.findById(id).orElseThrow(()->new GuideNotFoundException("Guide not found"));
    }

    public String updateGuideProfile(Long id, Guide g) {
        Guide past = repo.findById(id).orElse(null);
        if(past != null){
            past.setName(g.getName());
            past.setEmail(g.getEmail());
            repo.save(past);
            return "Guide details updated successfully !!";
        }
        else{
            return "Guide not Found !!";
        }
    }

    public String deactivateGuide(Long id) {
       if(repo.existsById(id)){
        repo.deleteById(id);
        return "Guide details deleted successfully";
       }
       return "Guide not Found";
    }

    public String patchGuideProfile(Long id, Guide g) {
        Guide past = repo.findById(id).orElse(null);       
        if(past != null){
            if(g.getName() != null) past.setName(g.getName());
            if(g.getEmail() != null) past.setEmail(g.getEmail());
            repo.save(past);
            return "Guide details updated successfully !!";
        }
        else{
            return "Guide not found";
        }
    }
}
