package com.example.quanlychamcong.services;

import com.example.quanlychamcong.models.CaLamModel;
import com.example.quanlychamcong.models.DoanhNghiep;
import com.example.quanlychamcong.utils.Database;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ShiftService {

    public List<CaLamModel> getAllShifts() {
        List<CaLamModel> shifts = new ArrayList<>();
        String sql = "SELECT * FROM ca_lam WHERE doanh_nghiep_id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, DoanhNghiep.CurrentID);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    CaLamModel ca = new CaLamModel();
                    ca.setCaId(rs.getInt("id"));
                    ca.setLoaiCa(rs.getString("loai_ca"));
                    Date d = rs.getDate("ngay_lam");
                    if (d != null) ca.setNgayLam(d.toLocalDate());
                    Time start = rs.getTime("gio_bat_dau");
                    if (start != null) ca.setGioBatDau(start.toLocalTime());
                    Time end = rs.getTime("gio_ket_thuc");
                    if (end != null) ca.setGioKetThuc(end.toLocalTime());
                    ca.setSoNhanVien(rs.getInt("so_nhan_vien"));
                    shifts.add(ca);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shifts;
    }

    public boolean addShift(CaLamModel ca) {
        String sql = "INSERT INTO ca_lam (doanh_nghiep_id, loai_ca, ngay_lam, gio_bat_dau, gio_ket_thuc, so_nhan_vien) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, DoanhNghiep.CurrentID);
            pstmt.setString(2, ca.getLoaiCa());
            pstmt.setDate(3, ca.getNgayLam() != null ? Date.valueOf(ca.getNgayLam()) : null);
            pstmt.setTime(4, ca.getGioBatDau() != null ? Time.valueOf(ca.getGioBatDau()) : null);
            pstmt.setTime(5, ca.getGioKetThuc() != null ? Time.valueOf(ca.getGioKetThuc()) : null);
            pstmt.setInt(6, ca.getSoNhanVien());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteShift(int id) {
        String sql = "DELETE FROM ca_lam WHERE id = ? AND doanh_nghiep_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.setInt(2, DoanhNghiep.CurrentID);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
