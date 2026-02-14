package com.studyopedia;

public class SmartUniSystem {

    public static void main(String[] args) {

        System.out.println("\n==========================================");
        System.out.println("       UNIVERSITY MANAGEMENT SYSTEM       ");
        System.out.println("==========================================");

//        Person person = new Person("Selim", 65, "salimileapa@gmail.com");
//        person.displayInfo();
//
//        Student student = new Student("Abdulbasit", 32, "sanchez564@gmail.com", 4.56);
//        System.out.println("The tuition for Abdulbasit is : $" + student.calcTuition());
//        student.displayInfo();
//
//        Professor prof = new Professor("Prof Rauf", 21, "kRauf@gmail.com", "Mechanical Engineering");
//        System.out.println("The Salary for Prof. Rauf is : $" + prof.getSalary());
//        prof.displayInfo();
        University myUni = new University();
        myUni.addMember(new Student("Abdulsomad", 43, "abdul@gmail.com", 4.87));
        myUni.addMember(new Student("Alexander", 463, "xendar45@gmail.com", 4.17));
        myUni.addMember(new Student("Magrette", 765, "mayor@gmail.com", 2.87));

        System.out.println("\n[ACTION] Searching for Members...");
        myUni.findMemberById(123);
        myUni.findMemberById(345);

        System.out.println("\n[ACTION] Processing Graduation...");
        myUni.removeMemberById(765);

        myUni.addMember(new Professor("Prof Ambali", 123, "amb@gmail.com", "Chemical Engineering"));
        System.out.println("\n==========================================");
        System.out.println("          FINAL UPDATED ROSTER            ");
        System.out.println("==========================================");
        myUni.displayAll();
    }
}
