package com.studyopedia;

public class Person {

    private String name;
    private int id;
    private String email;

    public Person(String name, int id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void stEmail(String email) {
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + " |ID :" + id + " |Email : " + email);
    }

}
