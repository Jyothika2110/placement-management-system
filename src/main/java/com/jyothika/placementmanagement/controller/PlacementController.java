package com.jyothika.placementmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jyothika.placementmanagement.entity.Placement;
import com.jyothika.placementmanagement.service.PlacementService;

@RestController
public class PlacementController {

    @Autowired
    private PlacementService service;

    // Create Placement
    @PostMapping("/placement")
    public Placement savePlacement(@RequestBody Placement placement) {
        return service.savePlacement(placement);
    }

    // Get All Placements
    @GetMapping("/placements")
    public List<Placement> getAllPlacements() {
        return service.getAllPlacements();
    }

    // Get Placement By Id
    @GetMapping("/placement/{id}")
    public Placement getPlacementById(@PathVariable int id) {
        return service.getPlacementById(id);
    }

    // Update Placement
    @PutMapping("/placement")
    public Placement updatePlacement(@RequestBody Placement placement) {
        return service.updatePlacement(placement);
    }

    // Delete Placement
    @DeleteMapping("/placement/{id}")
    public String deletePlacement(@PathVariable int id) {
        service.deletePlacement(id);
        return "Placement deleted successfully!";
    }
}