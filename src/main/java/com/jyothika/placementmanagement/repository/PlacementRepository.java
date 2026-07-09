package com.jyothika.placementmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jyothika.placementmanagement.entity.Placement;

public interface PlacementRepository extends JpaRepository<Placement, Integer> {

}