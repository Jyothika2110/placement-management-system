package com.jyothika.placementmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jyothika.placementmanagement.entity.Company;
import com.jyothika.placementmanagement.service.CompanyService;

@RestController
public class CompanyController {

    @Autowired
    private CompanyService service;

    // Create Company
    @PostMapping("/company")
    public Company saveCompany(@RequestBody Company company) {
        return service.saveCompany(company);
    }

    // Get All Companies
    @GetMapping("/companies")
    public List<Company> getAllCompanies() {
        return service.getAllCompanies();
    }

    // Get Company By Id
    @GetMapping("/company/{id}")
    public Company getCompanyById(@PathVariable int id) {
        return service.getCompanyById(id);
    }

    // Update Company
    @PutMapping("/company")
    public Company updateCompany(@RequestBody Company company) {
        return service.updateCompany(company);
    }

    // Delete Company
    @DeleteMapping("/company/{id}")
    public String deleteCompany(@PathVariable int id) {
        service.deleteCompany(id);
        return "Company deleted successfully!";
    }
}