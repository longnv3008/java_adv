package com.tony.springfull;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Demo Spring App Full 2023
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        QuanLy ql = (QuanLy) context.getBean("quanLy");
        ql.displayInfo();

        // NhanVien nv = (NhanVien) context.getBean("nhanvien1");
        // nv.hienthongtin();

        // Employee employee = context.getBean("emp", Employee.class);
        // employee.viewInfo();
    }
}
