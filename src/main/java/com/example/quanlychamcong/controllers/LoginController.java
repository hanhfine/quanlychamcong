package com.example.quanlychamcong.controllers;

import com.example.quanlychamcong.models.DoanhNghiep;
import com.example.quanlychamcong.services.LoginService;
import com.example.quanlychamcong.views.LoginView;
import com.example.quanlychamcong.views.MainWindow;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class LoginController {
    private LoginView view;
    private LoginService service;

    public LoginController(LoginView view, LoginService service) {
        this.view = view;
        this.service = service;

        this.view.addLoginListener(new LoginListener());
    }

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            if (username.isEmpty() || password.isEmpty()) {
                view.showError("Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
                return;
            }

            Map<String, Object> doanhNghiepInfo = service.login(username, password);

            if (doanhNghiepInfo != null) {
                DoanhNghiep.CurrentID = (int) doanhNghiepInfo.get("id");
                String tenDoanhNghiep = (String) doanhNghiepInfo.get("ten_doanh_nghiep");
                
                view.showSuccess("Đăng nhập thành công! Chào mừng " + tenDoanhNghiep);
                view.close();
                
                MainWindow main = new MainWindow(tenDoanhNghiep);
                main.setVisible(true);
            } else {
                view.showError("Sai tên đăng nhập hoặc mật khẩu.");
            }
        }
    }
}
