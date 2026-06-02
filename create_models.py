import os

base_dir = "/Users/nguyenhoangduong/Downloads/quanlychamcong-master 2/quanlychamcong-java/src/main/java/com/example/quanlychamcong/models"

models = {
    "EmployeesModel.java": """package com.example.quanlychamcong.models;

import lombok.Data;

@Data
public class EmployeesModel {
    private int employeeID;
    private String name;
    private String department;
    private String phoneNumbers;
    private String shiftType;
    private int totalShiftsToday;
    private String status;
}
""",
    "CaLamModel.java": """package com.example.quanlychamcong.models;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CaLamModel {
    private int caId;
    private String loaiCa;
    private LocalDate ngayLam;
    private LocalTime gioBatDau;
    private LocalTime gioKetThuc;
    private int soNhanVien;
}
""",
    "AttendanceModel.java": """package com.example.quanlychamcong.models;

import lombok.Data;
import java.time.LocalTime;

@Data
public class AttendanceModel {
    private int nhanVienId;
    private String hoTen;
    private String chucVu;
    private LocalTime gioBatDau;
    private LocalTime gioKetThuc;
    private LocalTime gioVao;
    private LocalTime gioRa;
    private String trangThai;
}
""",
    "MonthlySalary.java": """package com.example.quanlychamcong.models;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MonthlySalary {
    private int id;
    private String nhanVienId;
    private String hoTen;
    private String thang;
    private BigDecimal tongLuongCoBan;
    private BigDecimal tongPhuCap;
    private BigDecimal tongTangCa;
    private BigDecimal tongTruBaoHiem;
    private BigDecimal tongTruThue;
    private BigDecimal thucLinhThang;
    private String ngayChotLuong;
}
""",
    "SalaryDay.java": """package com.example.quanlychamcong.models;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SalaryDay {
    private String nhanVienId;
    private String hoTen;
    private BigDecimal luongCoBanNgay;
    private BigDecimal phuCap;
    private BigDecimal luongTangCa;
    private BigDecimal truThue;
    private BigDecimal thucLinhNgay;
    private String trangThai;
    private BigDecimal phutTangCa;
}
""",
    "NhanVien.java": """package com.example.quanlychamcong.models;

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
""",
    "DoanhNghiep.java": """package com.example.quanlychamcong.models;

public class DoanhNghiep {
    public static int CurrentID = 1; // Default
}
"""
}

for filename, content in models.items():
    with open(os.path.join(base_dir, filename), "w") as f:
        f.write(content)

print("Created models.")
