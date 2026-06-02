package com.example.quanlychamcong.services;

import com.example.quanlychamcong.models.DoanhNghiep;
import com.example.quanlychamcong.models.NhanVien;
import com.example.quanlychamcong.utils.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    public List<NhanVien> getAllEmployees() {
        List<NhanVien> employees = new ArrayList<>();
        String sql = "SELECT * FROM nhan_vien WHERE doanh_nghiep_id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, DoanhNghiep.CurrentID);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    NhanVien nv = new NhanVien();
                    nv.setId(rs.getInt("id"));
                    nv.setDoanhNghiepId(rs.getInt("doanh_nghiep_id"));
                    nv.setTaiKhoanId(rs.getInt("tai_khoan_id"));
                    nv.setHoTen(rs.getString("ho_ten"));
                    nv.setSoDienThoai(rs.getString("so_dien_thoai"));
                    nv.setChucVu(rs.getString("chuc_vu"));
                    employees.add(nv);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    public boolean addEmployee(NhanVien nv) {
        String sql = "INSERT INTO nhan_vien (doanh_nghiep_id, tai_khoan_id, ho_ten, so_dien_thoai, chuc_vu) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, DoanhNghiep.CurrentID);
            pstmt.setObject(2, nv.getTaiKhoanId() == 0 ? null : nv.getTaiKhoanId());
            pstmt.setString(3, nv.getHoTen());
            pstmt.setString(4, nv.getSoDienThoai());
            pstmt.setString(5, nv.getChucVu());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEmployee(NhanVien nv) {
        String sql = "UPDATE nhan_vien SET ho_ten = ?, so_dien_thoai = ?, chuc_vu = ? WHERE id = ? AND doanh_nghiep_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nv.getHoTen());
            pstmt.setString(2, nv.getSoDienThoai());
            pstmt.setString(3, nv.getChucVu());
            pstmt.setInt(4, nv.getId());
            pstmt.setInt(5, DoanhNghiep.CurrentID);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM nhan_vien WHERE id = ? AND doanh_nghiep_id = ?";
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
