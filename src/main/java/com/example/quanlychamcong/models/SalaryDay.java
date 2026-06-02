package com.example.quanlychamcong.models;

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
