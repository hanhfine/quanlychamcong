package com.example.quanlychamcong.services;

import com.example.quanlychamcong.models.MonthlySalary;
import com.example.quanlychamcong.models.DoanhNghiep;
import com.example.quanlychamcong.utils.Database;

import java.sql.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PayrollService {

    public List<MonthlySalary> getPayrollByMonth(String thang) {
        List<MonthlySalary> list = new ArrayList<>();
        String sql = "SELECT * FROM bang_luong_thang WHERE thang = ? AND doanh_nghiep_id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setString(1, thang);
            pstmt.setInt(2, DoanhNghiep.CurrentID);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    MonthlySalary ms = new MonthlySalary();
                    ms.setId(rs.getInt("id"));
                    ms.setNhanVienId(rs.getString("nhan_vien_id"));
                    ms.setHoTen(rs.getString("ho_ten"));
                    ms.setThang(rs.getString("thang"));
                    ms.setTongLuongCoBan(rs.getBigDecimal("tong_luong_co_ban"));
                    ms.setTongPhuCap(rs.getBigDecimal("tong_phu_cap"));
                    ms.setTongTangCa(rs.getBigDecimal("tong_tang_ca"));
                    ms.setTongTruBaoHiem(rs.getBigDecimal("tong_tru_bao_hiem"));
                    ms.setTongTruThue(rs.getBigDecimal("tong_tru_thue"));
                    ms.setThucLinhThang(rs.getBigDecimal("thuc_linh_thang"));
                    ms.setNgayChotLuong(rs.getString("ngay_chot_luong"));
                    list.add(ms);
                }
            }
        } catch (SQLException e) {
            // Ignore if table doesn't exist yet
        }
        return list;
    }

    public boolean calculatePayroll(String thang) {
        // Pseudo-logic to simulate payroll calculation
        String sql = "INSERT INTO bang_luong_thang (nhan_vien_id, ho_ten, thang, tong_luong_co_ban, tong_phu_cap, tong_tang_ca, tong_tru_bao_hiem, tong_tru_thue, thucLinh_thang, ngay_chot_luong, doanh_nghiep_id) " +
                     "SELECT nv.id, nv.ho_ten, ?, 5000000, 500000, 0, 0, 0, 5500000, ?, ? " +
                     "FROM nhan_vien nv WHERE nv.doanh_nghiep_id = ?";
                     
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, thang);
            pstmt.setString(2, LocalDate.now().toString());
            pstmt.setInt(3, DoanhNghiep.CurrentID);
            pstmt.setInt(4, DoanhNghiep.CurrentID);
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
