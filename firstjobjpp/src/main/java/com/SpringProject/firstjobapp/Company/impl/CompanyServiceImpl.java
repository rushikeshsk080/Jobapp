package com.SpringProject.firstjobapp.Company.impl;

import com.SpringProject.firstjobapp.Company.Company;
import com.SpringProject.firstjobapp.Company.CompanyRepository;
import com.SpringProject.firstjobapp.Company.CompanyService;
import jakarta.persistence.Id;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImpl implements CompanyService {

    CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> findAllCompany() {
        return companyRepository.findAll();
    }

    @Override
    public String createCompany(Company company) {
        companyRepository.save(company);
        return "Added sucessFully";
    }

    @Override
    public Company findCompanyById(Long id) {


        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public  String  updateCompanybyId(Long id, Company company) {

        Optional<Company> companyOptional = companyRepository.findById(id);
        if(companyOptional.isPresent()){
            Company company1 =companyOptional.get();
            company1.setId(company.getId());
            company1.setName(company.getName());
            company1.setDescription(company.getDescription());

            companyRepository.save(company1);
        }
        return "updated sucessfully" ;
    }

    @Override
    public boolean deleteCompanyById(Long id) {
        if(companyRepository.existsById(id)){
            companyRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
