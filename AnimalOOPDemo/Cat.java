package org.example.OOPTraining.AnimalOOPDemo;

public class Cat implements AnimalBehaviour {

    private String name;
    private String catType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCatType() {
        return catType;
    }

    public void setCatType(String catType) {
        this.catType = catType;
    }

    public void meow() {
        IO.println("Meow");
    }

    @Override
    public void eat() {
        IO.println(this.name + " cat" + "eats food");
    }

    @Override
    public void sleep() {
        IO.println(this.name + " cat" + "sleeps");
    }

    @Override
    public void run() {
        IO.println(this.name + " cat" + "runs");

    }

    @Override
    public void makeSound() {
        meow();
    }

    @Override
    public void printAllValue() {
        IO.println(
                "Cat{" +
                        "name='" + name + '\'' +
                        ", catType='" + catType + '\'' +
                        '}'
        );
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", catType='" + catType + '\'' +
                '}';
    }
}
