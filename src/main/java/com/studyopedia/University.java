package com.studyopedia;

import java.util.ArrayList;

public class University {

    private ArrayList<Person> members;

    public University() {
        this.members = new ArrayList<>();
    }

    public void addMember(Person p) {
        members.add(p);
    }

    public void displayAll() {
        System.out.println("-----SMART UNIVERSITY SYSTEM.-----");
        for (Person p : members) {
            p.displayInfo();
            System.out.println("--------------------");
        }
    }

    public void findMemberById(int searchId) {
        boolean found = false;
        for (Person p : members) {
            if (p.getId() == searchId) {
                System.out.println("Candidate found");
                p.displayInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Candidate with ID " + searchId + " is not found");
        }
    }

    public void removeMemberById(int removeId) {
        boolean removed = false;
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == removeId) {
                System.out.println("Removing: " + members.get(i).getName());
                members.remove(i);
                removed = true;
                break;
            }
        }
        if (removed) {
            System.out.println("Candidate is successful graduated");
        } else {
            System.out.println("Candidate is not from the University");
        }
    }

}
