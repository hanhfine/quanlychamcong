package com.example.quanlychamcong.services;

import com.example.quanlychamcong.models.AttendanceModel;
import com.example.quanlychamcong.models.DoanhNghiep;
import com.example.quanlychamcong.utils.Database;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AttendanceService {

    public List<AttendanceModel> getAttendanceToday() {
        List<AttendanceModel> list = new ArrayList<>();
        String sql = "SELECT nv.id as nhanVienId, nv.ho_ten, nv.chuc_vu, " +
                     "c.gio_vao, c.gio_ra, c.trang_thai " +
                     "FROM nhan_vien nv " +
                     "LEFT JOIN cham_cong c ON nv.id = c.nhan_vien_id AND c.ngay_cham_cong = ? " +
                     "WHERE nv.doanh_nghiep_id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setDate(1, Date.valueOf(LocalDate.now()));
            pstmt.setInt(2, DoanhNghiep.CurrentID);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    AttendanceModel am = new AttendanceModel();
                    am.setNhanVienId(rs.getInt("nhanVienId"));
                    am.setHoTen(rs.getString("ho_ten"));
                    am.setChucVu(rs.getString("chuc_vu"));
                    
                    Time tVao = rs.getTime("gio_vao");
                    if (tVao != null) am.setGioVao(tVao.toLocalTime());
                    
                    Time tRa = rs.getTime("gio_ra");
                    if (tRa != null) am.setGioRa(tRa.toLocalTime());
                    
                    am.setTrangThai(rs.getString("trang_thai"));
                    if (am.getTrangThai() == null) am.setTrangThai("Chưa chấm công");
                    
                    list.add(am);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean checkIn(int nhanVienId) {
        String sql = "INSERT INTO cham_cong (nhan_vien_id, ngay_cham_cong, gio_vao, trang_thai) VALUES (?, ?, ?, 'Có mặt') " +
                     "ON DUPLICATE KEY UPDATE gio_vao = VALUES(gio_vao)";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, nhanVienId);
            pstmt.setDate(2, Date.valueOf(LocalDate.now()));
            pstmt.setTime(3, Time.valueOf(LocalTime.now()));
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkOut(int nhanVienId) {
        String sql = "UPDATE cham_cong SET gio_ra = ? WHERE nhan_vien_id = ? AND ngay_cham_cong = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setTime(1, Time.valueOf(LocalTime.now()));
            pstmt.setInt(2, nhanVienId);
            pstmt.setDate(3, Date.valueOf(LocalDate.now()));
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
