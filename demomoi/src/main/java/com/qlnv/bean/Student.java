package com.qlnv.bean;

public class Student {

    private Food food;
    public Student(Food food){
        System.out.println("Student's constructor.");
        this.food = food;
    }

    public void setFood(Food food) {
        System.out.println("setFood() method");
        this.food = food;

    }

    public void printDetails(){
        this.food.display2();
    }
}
