package org.example.OOPTraining.AnimalOOPDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnimalSystemMain {

    static List<AnimalBehaviour> animalsList = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    static void main() {

        animalInput();
    }

    public static void animalInput() {
        Boolean exit = false;
        while (exit == false) {
            IO.println("""
                    Which type of animal you need
                    1- Dog
                    2- Cat
                    3- Animal
                    4- Print All Data
                    5- Exit
                    """);
            Integer option = scanner.nextInt();

            if (option.equals(1)) {
                animalsList.add(dogDemo());
            } else if (option.equals(2)) {
                animalsList.add(catDemo());
            } else if (option.equals(3)) {
                animalsList.add(animalDemo());
            } else if (option.equals(4)) {
                for (AnimalBehaviour a : animalsList) {
                    IO.println("Data: ");
                    a.printAllValue();
                }
            } else if (option.equals(5)) {
                exit = true;
            }
        }

    }

    public static Animal animalDemo() {
        Animal animal = new Animal();

        Scanner scanner = new Scanner(System.in);
        IO.println("Enter animal Id: ");
        Integer id = scanner.nextInt();
        animal.setId(id);

        animal.setType(IO.readln("Enter animal type: "));

        List<String> foodInputs = new ArrayList<>();
        Boolean exitInputForFoodItems = true;
        while (exitInputForFoodItems == true) {
            String foodInput = IO.readln("Enter food item: ");
            foodInputs.add(foodInput);

            String exit = IO.readln("If you want to continue press any key, If you are done enter 'x' ");
            if (exit.equals("x")) {
                exitInputForFoodItems = false;
            }
        }
        animal.setFoodItems(foodInputs);

        animal.eat();
        animal.run();
        animal.makeSound();
        animal.sleep();

        return animal;
    }

    public static Dog dogDemo() {
        Dog dog = new Dog();
        dog.setName(IO.readln("Enter Dog's name: "));
        IO.println("Enter Dog's age: ");
        dog.setAge(scanner.nextInt());

        dog.eat();
        dog.run();
        dog.sleep();
        dog.makeSound();

        dog.info();
        dog.bark();
        return dog;
    }

    public static Cat catDemo() {
        Cat cat = new Cat();
        cat.setCatType(IO.readln("Enter Cat type: "));
        cat.setName(IO.readln("Enter Cat Name: "));

        cat.eat();
        cat.makeSound();
        cat.run();
        cat.sleep();

        cat.meow();
        return cat;
    }
}
