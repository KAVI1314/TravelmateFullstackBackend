package com.example.TravelMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TravelMate.entity.TravelPackage;
import com.example.TravelMate.exception.TravelPackageNotFoundException;
import com.example.TravelMate.repository.TravelPackageRepository;

@Service
public class TravelPackageService {

    @Autowired
    private TravelPackageRepository travelPackageRepository;

    public List<TravelPackage> explorePackages() {
        return travelPackageRepository.findAll();
    }

    public TravelPackage publishPackage(TravelPackage travelPackage) {
        return travelPackageRepository.save(travelPackage);
    }

    public TravelPackage findPackage(Long id) {
        return travelPackageRepository.findById(id)
                .orElseThrow(() -> new TravelPackageNotFoundException("Travel Package not found"));
    }

    public TravelPackage modifyPackage(Long id, TravelPackage details) {
        TravelPackage existing = travelPackageRepository.findById(id)
                .orElseThrow(() -> new TravelPackageNotFoundException("Travel Package not found"));

        existing.setPackageName(details.getPackageName());
        existing.setDescription(details.getDescription());
        existing.setDurationDays(details.getDurationDays());
        existing.setPrice(details.getPrice());
        existing.setMaxGroupSize(details.getMaxGroupSize());
        existing.setPackageType(details.getPackageType());
        existing.setAvailable(details.isAvailable());

        return travelPackageRepository.save(existing);
    }

    public void archivePackage(Long id) {
        TravelPackage travelPackage = travelPackageRepository.findById(id)
                .orElseThrow(() -> new TravelPackageNotFoundException("Travel Package not found"));
        travelPackageRepository.delete(travelPackage);
    }
}