package service;

import model.Visitor;
import data.DataStore;

public class VisitorService {

    public void addVisitor(String name, int age) {
        if (age <= 0) {
            System.out.println("Invalid age");
            return;
        }

        Visitor visitor = new Visitor(name, age);
        DataStore.visitors.put(visitor.getId(), visitor);

        System.out.println("Visitor added successfully!");
    }

    public void viewVisitors() {
        if (DataStore.visitors.isEmpty()) {
            System.out.println("No visitors found");
            return;
        }

        for (Visitor v : DataStore.visitors.values()) {
            System.out.println(v);
        }
    }

    // 🔥 NEW METHOD (important)
    public void showVisitorsShort() {
        if (DataStore.visitors.isEmpty()) {
            System.out.println("No visitors available");
            return;
        }

        for (Visitor v : DataStore.visitors.values()) {
            System.out.println("ID: " + v.getId() + " | Name: " + v.getName());
        }
    }

    public Visitor getVisitor(int id) {
        return DataStore.visitors.get(id);
    }
}