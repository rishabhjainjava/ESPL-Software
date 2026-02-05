package com.espl.erp.entity;

public class DashboardKpi {
  private long machines;
  private long reports;
  private long employees;
  private long companies;
  private long parts;

  public DashboardKpi(long machines, long reports, long employees, long companies, long parts) {
    this.machines = machines;
    this.reports = reports;
    this.employees = employees;
    this.companies = companies;
    this.parts = parts;
  }

  public long getMachines() {
    return machines;
  }

  public long getReports() {
    return reports;
  }

  public long getEmployees() {
    return employees;
  }

  public long getCompanies() {
    return companies;
  }

  public long getParts() {
    return parts;
  }
}
