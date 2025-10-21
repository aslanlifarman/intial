package org.example;

public class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    public void play() {
        System.out.println(name + "topla oynayır");
    }
}