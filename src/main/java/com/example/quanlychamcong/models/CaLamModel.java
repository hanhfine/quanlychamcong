package com.example.quanlychamcong.models;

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
