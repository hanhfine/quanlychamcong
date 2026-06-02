package com.example.quanlychamcong.views;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JPanel {
    public DashboardView() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Bảng Điều Khiển");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitle, BorderLayout.NORTH);

        JPanel pnlStats = new JPanel(new GridLayout(1, 4, 20, 20));
        pnlStats.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        pnlStats.setBackground(Color.WHITE);

        pnlStats.add(createStatCard("Tổng Nhân Viên", "0"));
        pnlStats.add(createStatCard("Ca Làm Hôm Nay", "0"));
        pnlStats.add(createStatCard("Đã Chấm Công", "0"));
        pnlStats.add(createStatCard("Vắng Mặt", "0"));

        add(pnlStats, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(236, 240, 241));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 16));
        lblTitle.setForeground(new Color(127, 140, 141));

        JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
        lblValue.setFont(new Font("Arial", Font.BOLD, 36));
        lblValue.setForeground(new Color(44, 62, 80));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        return card;
    }
}
