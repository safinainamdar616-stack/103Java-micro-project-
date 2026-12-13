package com.example.employeepayroll.model;

public class Developer extends Employee {

    private double hours;
    private double hourlyRate;

    public Developer(String name, int id,
                     double hours, double hourlyRate) {

        super(name, id);

        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hours * hourlyRate;
    }

    @Override
    public String getEmployeeType() {
        return "Developer";
    }
}
