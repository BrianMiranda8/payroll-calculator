package org.example.models;

public class Employee {
    private int id;
    private String name;
    private double hoursWorked;
    private double payRate;

    public Employee(int id, String name, double hoursWorked, double payRate){
        this.id = id;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;

    }

    public Employee(String line){
        String[] employeeInfo = line.split("\\|");

        this.id = Integer.parseInt(employeeInfo[0]);
        this.name = employeeInfo[1];
        this.hoursWorked = Double.parseDouble(employeeInfo[2]);
        this.payRate = Double.parseDouble(employeeInfo[3]);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    public double grossPay(){
        return this.payRate * this.hoursWorked;
    }

    @Override
    public String toString() {
        return this.getName() + " worked " +this.getHoursWorked() + " at a rate of " + this.getPayRate() + " for a total of $"+this.grossPay();
    }
}
