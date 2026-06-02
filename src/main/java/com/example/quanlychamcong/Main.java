package com.example.quanlychamcong;

import com.example.quanlychamcong.controllers.LoginController;
import com.example.quanlychamcong.services.LoginService;
import com.example.quanlychamcong.views.LoginView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set System L&F for better UI appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            LoginView view = new LoginView();
            LoginService service = new LoginService();
            // Khởi tạo Controller và tự động bind events
            new LoginController(view, service);
            
            view.setVisible(true);
        });
    }
}
