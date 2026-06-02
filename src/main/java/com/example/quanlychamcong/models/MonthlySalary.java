package com.example.quanlychamcong.models;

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
