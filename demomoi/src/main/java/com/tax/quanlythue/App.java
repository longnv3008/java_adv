package com.tax.quanlythue;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(SinhVienConfig.class);

        //khoi tao doi tuong bean va set gia tri cho bean
        SinhVien sv = ctx.getBean(SinhVien.class);
        sv.setMa(1);
        sv.setHoTen("Ngoc Trinh");
        sv.setGia(3000);
        sv.setDiaChi("Zurich - Amsterdam - Settle");
        sv.hienThi();
    }
}
