package com.jyothika.placementmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jyothika.placementmanagement.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Integer> {

}