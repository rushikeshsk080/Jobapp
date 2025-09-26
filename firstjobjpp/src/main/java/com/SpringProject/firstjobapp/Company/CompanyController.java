package com.SpringProject.firstjobapp.Company;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public List<Company> getAllCompanies(){
        return companyService.findAllCompany();
    }

    @PostMapping()
    public String createCompay(@RequestBody Company company){
        companyService.createCompany(company);
        return "Added Sucessfully";
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id){
        Company company = companyService.findCompanyById(id);
        if(company != null) {
            return new ResponseEntity<>(company , HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(@PathVariable Long id, @RequestBody Company company){

         companyService.updateCompanybyId(id ,company);
         return new ResponseEntity<>("Company is updated sucessfully .." , HttpStatus.OK);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity <Boolean> companyDeleteByID(@PathVariable Long id){

        Boolean com =companyService.deleteCompanyById(id);
        if (com) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


}
