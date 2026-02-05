package com.espl.erp.service;

import com.espl.erp.entity.Company;
import com.espl.erp.repository.CompanyRepository;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {
  private final CompanyRepository companyRepository;

  public CompanyService(CompanyRepository companyRepository) {
    this.companyRepository = companyRepository;
  }

  public Page<Company> searchCompanies(String query, Pageable pageable) {
    Specification<Company> specification = (root, cq, cb) -> {
      if (query == null || query.isBlank()) {
        return cb.conjunction();
      }
      String likeQuery = "%" + query.toLowerCase() + "%";
      List<Predicate> predicates = new ArrayList<>();
      predicates.add(cb.like(cb.lower(root.get("companyName")), likeQuery));
      predicates.add(cb.like(cb.lower(root.get("clientName")), likeQuery));
      predicates.add(cb.like(cb.lower(root.get("companyCode")), likeQuery));
      predicates.add(cb.like(cb.lower(root.get("email")), likeQuery));
      return cb.or(predicates.toArray(new Predicate[0]));
    };
    return companyRepository.findAll(specification, pageable);
  }

  public Company saveCompany(Company company) {
    return companyRepository.save(company);
  }
}
