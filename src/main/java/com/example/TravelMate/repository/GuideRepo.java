package com.example.TravelMate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TravelMate.entity.Guide;

public interface GuideRepo extends JpaRepository<Guide, Long>{
}
