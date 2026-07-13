package com.example.server.repository;

import com.example.server.model.Region;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<Region , Long> {
}