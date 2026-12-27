package ru.job.oop;

public class Cat {
    private String food;
    private String name;

    public void eat(String meat) {
        this.food = meat;
    }

    public void nameOfCat(String nickname) {
        this.name = nickname;
    }

    public void show () {
        System.out.println(this.name);
        System.out.println(this.food);

    }

    public static void main(String[] args) {
        Cat gav = new Cat();
        System.out.println("There are name of first cat and its food:");
        gav.nameOfCat("Gav");
        gav.eat("kotleta");
        gav.show();
        Cat dark = new Cat();
        System.out.println("There are name of second cat and its food:");
        dark.nameOfCat("Dark");
        dark.eat("fish");
        dark.show();
    }
}
