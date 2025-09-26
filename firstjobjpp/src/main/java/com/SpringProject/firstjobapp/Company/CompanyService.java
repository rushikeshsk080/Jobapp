package com.SpringProject.firstjobapp.Company;

import jakarta.persistence.Id;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CompanyService {


    public List<Company> findAllCompany();

    public String createCompany(Company company);

    public Company findCompanyById(Long id);

    public String updateCompanybyId(Long id ,Company company);
    public boolean deleteCompanyById(Long id);
}
