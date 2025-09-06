package com.qlnv.bean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("Beans_2.xml");
        Student stu = (Student) context.getBean("student");
        stu.printDetails();
    }
}