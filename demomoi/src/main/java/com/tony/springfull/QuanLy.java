package com.tony.springfull;

import java.util.Iterator;
import java.util.List;

public class QuanLy {
    private int id;
    private String name;
    private List<HaiSan> listseafood;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<HaiSan> getListseafood() {
        return listseafood;
    }

    public void setListseafood(List<HaiSan> listseafood) {
        this.listseafood = listseafood;
    }

    public void displayInfo() {
        System.out.println("Ma: " + id + ". Ho ten: " + name);
        System.out.println("Danh sach hai san:");
        Iterator<HaiSan> itr = listseafood.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}