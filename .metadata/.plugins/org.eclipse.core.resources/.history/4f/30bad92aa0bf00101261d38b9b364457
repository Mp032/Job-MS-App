package com.ms.companyms.allData;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@GetMapping
	public ResponseEntity<List<Company>> allCompanies() {
		return new ResponseEntity<List<Company>>(companyService.findAll(), HttpStatus.OK);
	}

	@GetMapping("/{companyId}")
	public ResponseEntity<Company> specificCompany(@PathVariable Long companyId) {
		Company company = companyService.getByCompanyId(companyId);
		if (company != null)
			return new ResponseEntity<Company>(company, HttpStatus.OK);
		return new ResponseEntity<Company>(HttpStatus.NOT_FOUND);
	}

	@PostMapping
	public ResponseEntity<String> createCompany(@RequestBody Company company) {
		Company postCompany = companyService.createCompany(company);
		if(postCompany != null)
			return new ResponseEntity<String>("Company Created Successfully", HttpStatus.CREATED);
		return new ResponseEntity<String>("Company Not Created" , HttpStatus.BAD_REQUEST);
	}

	@PutMapping("/{companyId}")
	public ResponseEntity<String> updateCompany(@RequestBody Company updatedCompany, @PathVariable Long companyId) {
		boolean updated = companyService.updateCompany(updatedCompany, companyId);
		if (updated)
			return new ResponseEntity<String>("Company Updated Successfully", HttpStatus.ACCEPTED);
		return new ResponseEntity<String>("Company Not Updated", HttpStatus.NOT_ACCEPTABLE);

	}

	@DeleteMapping("/{companyId}")
	public ResponseEntity<String> deleteCompany(@PathVariable Long companyId) {
		boolean deleted = companyService.deleteCompany(companyId);
		if (deleted)
			return new ResponseEntity<String>("Company Deleted Successfully", HttpStatus.NO_CONTENT);
		return new ResponseEntity<String>("Company Not Deleted", HttpStatus.BAD_REQUEST);

	}

}
