package org.example;

public class Student extends Person {

    private String university;

    public Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }

    @Override
    public void printInfo(){
        System.out.println("Имя: " + getName() + ", возраст: " + getAge() + ", " +getUniversity());
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}
