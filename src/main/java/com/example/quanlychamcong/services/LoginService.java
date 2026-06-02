package com.example.quanlychamcong.services;

import com.example.quanlychamcong.utils.Database;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class LoginService {

    public String computeSha256Hash(String rawData) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawData.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, Object> login(String username, String rawPassword) {
        String passHash = computeSha256Hash(rawPassword);
        String sql = "SELECT dn.ten_doanh_nghiep, dn.id " +
                     "FROM tai_khoan tk " +
                     "JOIN doanh_nghiep dn ON tk.id = dn.tai_khoan_chu_so_huu " +
                     "WHERE tk.so_dien_thoai = ? AND tk.mat_khau_hash = ? AND tk.vai_tro = 'owner'";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, passHash);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Map<String, Object> doanhNghiepInfo = new HashMap<>();
                    doanhNghiepInfo.put("ten_doanh_nghiep", rs.getString("ten_doanh_nghiep"));
                    doanhNghiepInfo.put("id", rs.getInt("id"));
                    return doanhNghiepInfo;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
