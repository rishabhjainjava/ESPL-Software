package com.espl.erp.service;

import com.espl.erp.entity.DashboardKpi;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
  public DashboardKpi getKpis() {
    return new DashboardKpi(2264, 619, 31, 225, 2105);
  }
}
