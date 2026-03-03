package com.bfteam2.interviews.nonweb;

public final class Immuable {
    private final String name;
    private final int age;

    public Immuable(String name, int age){
        this.name=name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
