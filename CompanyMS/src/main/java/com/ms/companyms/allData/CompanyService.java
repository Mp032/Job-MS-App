package com.ms.companyms.allData;

import java.util.List;

public interface CompanyService {

	public List<Company> findAll();

	public Company getByCompanyId(Long companyId);

	public Company createCompany(Company company);

	public boolean updateCompany(Company updatedcompany, Long companyId);

	public boolean deleteCompany(Long companyId);

}
