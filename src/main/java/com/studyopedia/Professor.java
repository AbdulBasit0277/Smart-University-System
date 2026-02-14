package com.studyopedia;

public class Professor extends Person {

    private final String department;

    public Professor(String name, int id, String email, String department) {
        super(name, id, email);
        this.department = department;
    }

    public double getSalary() {
        return 15000.0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department.toUpperCase());
        System.out.println("Montly Salary : $" + getSalary());
    }

}
