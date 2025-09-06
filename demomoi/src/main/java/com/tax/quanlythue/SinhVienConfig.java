package com.tax.quanlythue;
import org.springframework.context.annotation.*;

@Configuration
public class SinhVienConfig {
    @Bean
    public SinhVien helloWorld(){
        return new SinhVien();
    }
}
