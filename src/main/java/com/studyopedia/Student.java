package com.studyopedia;

public class Student extends Person {

    private final double gpa;

    public Student(String name, int id, String email, double gpa) {
        super(name, id, email);
        this.gpa = gpa;
    }

    public String getGrade() {
        if (gpa > 4.5) {
            return "First Class Honor";
        } else if (gpa > 3.5) {
            return "Second Class Upper Division";
        } else if (gpa > 2.5) {
            return "Second Class Lower Division";
        } else {
            return "Pass";
        }

    }

    public double calcTuition() {
        final double Tuition = 25000.0;
        if (gpa > 4.5) {
            return Tuition * 0.7;
        }
        return Tuition;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("GPA: " + gpa + "|Status : " + getGrade());
        System.out.println("Tuition Due : $" + calcTuition());
   }
}


