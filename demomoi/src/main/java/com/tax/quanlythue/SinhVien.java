package com.tax.quanlythue;

public class SinhVien {
    private int ma;
    private String hoTen;
    private int gia;
    private String diaChi;

    public int getMa() {
        return ma;
    }

    public void setMa(int ma) {
        this.ma = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public void hienThi() {
        System.out.println("Ma = " + ma + ". Ho ten: " + hoTen + ". Gia: " + gia + ". Dia chi: " + diaChi);
    }
}