package com.jyothika.placementmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jyothika.placementmanagement.entity.Company;
import com.jyothika.placementmanagement.repository.CompanyRepository;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository repository;

    // Create Company
    public Company saveCompany(Company company) {
        return repository.save(company);
    }

    // Get All Companies
    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    // Get Company By Id
    public Company getCompanyById(int id) {
        return repository.findById(id).get();
    }

    // Update Company
    public Company updateCompany(Company company) {
        return repository.save(company);
    }

    // Delete Company
    public void deleteCompany(int id) {
        repository.deleteById(id);
    }
}