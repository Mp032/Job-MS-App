package com.ms.companyms.allData;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyServiceImpl implements CompanyService {

	@Autowired
	private CompanyRepository companyRepository;

	@Override
	public List<Company> findAll() {
		return companyRepository.findAll();
	}

	@Override
	public Company getByCompanyId(Long companyId) {
		return companyRepository.findById(companyId).orElse(null);
	}

	@Override
	public Company createCompany(Company company) {
		return companyRepository.save(company);
	}

	@Override
	public boolean updateCompany(Company updatedcompany, Long companyId) {
		Optional<Company> optionalCompany = companyRepository.findById(companyId);
		if(optionalCompany.isPresent())
		{
			Company companyToUpdate = optionalCompany.get();
			companyToUpdate.setCompanyName(updatedcompany.getCompanyName());
			companyToUpdate.setCompanyDescription(updatedcompany.getCompanyDescription());
			
			companyRepository.save(companyToUpdate);
			return true;
		}
		return false;
	}

	@Override
	public boolean deleteCompany(Long companyId) {
		if(companyRepository.existsById(companyId))
		{
			companyRepository.deleteById(companyId);
			return true;
		}
		return false;
	}

}
