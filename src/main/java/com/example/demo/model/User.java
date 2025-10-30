package com.example.demo.model;

public class User {
    private String name;
    private int age;
    private String city;

    public User(String name, int age, String city){
        this.name = name;
        this.age = age;
        this.city = city;
    }

//    Getter for name
    public String getName(){
        return  name;
    }

//    Setter for name
    public void setName(String name){
        this.name = name;
    }

//    Getter for age
    public int getAge(){
        return age;
    }

//    Setter for age
    public void setAge(int age){
        this.age = age;
    }

//    Getter for city
    public String getCity(){
        return city;
    }

//    Setter for city
    public void setCity(String city){
        this.city = city;
    }
}
