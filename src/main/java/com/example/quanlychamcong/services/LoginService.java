package com.example.quanlychamcong.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

@Service
public class LoginService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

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
        
        List<Map<String, Object>> results = jdbcTemplate.queryForList(sql, username, passHash);
        
        if (results != null && !results.isEmpty()) {
            return results.get(0); // Return first match (id, ten_doanh_nghiep)
        }
        return null;
    }
}
