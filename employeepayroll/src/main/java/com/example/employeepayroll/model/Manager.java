package com.example.employeepayroll.model;

public class Manager extends Employee {

    private double basicSalary;
    private double bonus;

    public Manager(String name, int id,
                   double basicSalary, double bonus) {

        super(name, id);

        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }

    @Override
    public String getEmployeeType() {
        return "Manager";
    }
}
