package org.example.OOPTraining.AnimalOOPDemo;

public class Dog implements AnimalBehaviour {

    private String name;

    private Integer age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        if (age > 0) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    public void bark() {
        IO.println(this.name + " says woof");
    }

    public void info() {
        IO.println("Name: " + this.name + "\t" + "Age: " + this.age);
    }

    @Override
    public void eat() {
        IO.println("Dog" + " eats");
    }

    @Override
    public void sleep() {
        IO.println("Dog" + " sleeps");

    }

    @Override
    public void run() {
        IO.println("Dog" + " runs");

    }

    @Override
    public void makeSound() {
        bark();
    }

    @Override
    public void printAllValue() {
        IO.println("Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}');
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
