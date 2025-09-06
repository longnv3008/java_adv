package com.example.demomoi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class DemomoiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemomoiApplication.class, args);
		System.out.println("Chao mua bao - Minh la Sam Sung day !");

		ApplicationContext context = new ClassPathXmlApplicationContext("Beans_1.xml");
		Calculator calculator = (Calculator)context.getBean("maytinh");
		int a = 8;
		int b = 5;
		int sum = calculator.add(a, b);
		int minus = calculator.minus(a, b);
		int multi = calculator.multiple(a, b);
		int dev = calculator.devide(a, b);
		System.out.println("Tong = " + sum);
		System.out.println("Hieu = " + minus);
		System.out.println("Tich = " + multi);
		System.out.println("Thuong = " + dev);
	}

}
