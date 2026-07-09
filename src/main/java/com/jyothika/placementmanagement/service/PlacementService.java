package com.jyothika.placementmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jyothika.placementmanagement.entity.Placement;
import com.jyothika.placementmanagement.repository.PlacementRepository;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepository repository;

    // Create Placement
    public Placement savePlacement(Placement placement) {
        return repository.save(placement);
    }

    // Get All Placements
    public List<Placement> getAllPlacements() {
        return repository.findAll();
    }

    // Get Placement By Id
    public Placement getPlacementById(int id) {
        return repository.findById(id).get();
    }

    // Update Placement
    public Placement updatePlacement(Placement placement) {
        return repository.save(placement);
    }

    // Delete Placement
    public void deletePlacement(int id) {
        repository.deleteById(id);
    }
}