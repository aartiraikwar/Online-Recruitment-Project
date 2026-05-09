package com.dsu.recruitment.model;

public class Job {

    int jobId;
    String company;
    String designation;
    int salary;
    String location;

    public Job() {
    }

    public Job(String company, String designation, int salary, String location) {
        this.company = company;
        this.designation = designation;
        this.salary = salary;
        this.location = location;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return jobId + " " + company + " " + designation + " " + salary + " " + location;
    }
}