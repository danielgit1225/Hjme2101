package org.example;

public class Animal {
    private String name;

    public Animal() {
    }


    public void makeSound(){
        System.out.println("Животное издает звук");
    }

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
