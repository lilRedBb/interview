package com.bfteam2.interviews.nonweb;

import com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer;

public class User {
    private String name;
    private String city;
    private  int age;

    private User(Builder builder){
        this.name = builder.name;
        this.city = builder.city;
        this.age = builder.age;
    }

    public static class Builder{
        private String name;
        private String city;
        private int age;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }
        public User build(){
            return new User(this);
        }
    }

    public static void main(String[] args) {
        User user = new Builder()
                .name("jk")
                .city("nj")
                .age(43)
                .build();
    }
}
