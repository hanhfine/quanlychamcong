package com.example.quanlychamcong.models;

import lombok.Data;

@Data
public class NhanVien {
    private int id;
    private int doanhNghiepId;
    private int taiKhoanId;
    private String hoTen;
    private String soDienThoai;
    private String chucVu;
}
