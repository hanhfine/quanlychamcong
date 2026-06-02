package com.example.quanlychamcong.models;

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
