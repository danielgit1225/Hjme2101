package org.example;

public class Manager extends Employee {
    private int bonus;

    public Manager(String name, int salary, int bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    public void getTotalSalary(){
        System.out.println("Имя: " + getName() + ", зарплатa с учётом бонусов: " + (getSalary() + getBonus() ));
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }
}
