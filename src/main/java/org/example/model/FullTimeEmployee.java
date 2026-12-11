package org.example.model;

public class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name,double monthlySalary)
    {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary(){
        return monthlySalary;
    }

    @Override
    public String getEmployeeType(){
        return "FULL_TIME";
    }










}
