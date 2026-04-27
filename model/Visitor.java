package model;

public class Visitor {
    private static int counter = 1;

    private int id;
    private String name;
    private int age;

    public Visitor(String name, int age) {
        this.id = counter++;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Visitor ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}