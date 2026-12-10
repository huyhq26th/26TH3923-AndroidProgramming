package com.example.baith8_recyclerview;

public class TinhThanh {
    private String tenTinh;
    private String moTa;
    private int hinhAnh;

    public TinhThanh(String tenTinh, String moTa, int hinhAnh) {
        this.tenTinh = tenTinh;
        this.moTa = moTa;
        this.hinhAnh = hinhAnh;
    }

    public String getTenTinh() {
        return tenTinh;
    }

    public void setTenTinh(String tenTinh) {
        this.tenTinh = tenTinh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public int getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(int hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
}