package com.example.quanlychamcong.views;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContent;
    private String tenDoanhNghiep;

    public MainWindow(String tenDoanhNghiep) {
        this.tenDoanhNghiep = tenDoanhNghiep;
        setTitle("Quản Lý Chấm Công - " + tenDoanhNghiep);
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));

        JLabel lblTitle = new JLabel("Menu");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(lblTitle);
        sidebar.add(Box.createVerticalStrut(20));

        JButton btnDashboard = createMenuButton("Bảng Điều Khiển");
        JButton btnEmployee = createMenuButton("Quản Lý Nhân Viên");
        JButton btnShift = createMenuButton("Quản Lý Ca Làm");
        JButton btnAttendance = createMenuButton("Chấm Công");
        JButton btnPayroll = createMenuButton("Bảng Lương");
        JButton btnLogout = createMenuButton("Đăng Xuất");

        sidebar.add(btnDashboard);
        sidebar.add(btnEmployee);
        sidebar.add(btnShift);
        sidebar.add(btnAttendance);
        sidebar.add(btnPayroll);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // Main Content Area
        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        
        mainContent.add(new DashboardView(), "Dashboard");
        mainContent.add(new EmployeeView(), "Employee");
        mainContent.add(new ShiftView(), "Shift");
        mainContent.add(new AttendanceView(), "Attendance");
        mainContent.add(new PayrollView(), "Payroll");

        add(mainContent, BorderLayout.CENTER);

        // Actions
        btnDashboard.addActionListener(e -> cardLayout.show(mainContent, "Dashboard"));
        btnEmployee.addActionListener(e -> cardLayout.show(mainContent, "Employee"));
        btnShift.addActionListener(e -> cardLayout.show(mainContent, "Shift"));
        btnAttendance.addActionListener(e -> cardLayout.show(mainContent, "Attendance"));
        btnPayroll.addActionListener(e -> cardLayout.show(mainContent, "Payroll"));
        btnLogout.addActionListener(e -> {
            this.dispose();
            // Optional: return to login view
            // new LoginController(new LoginView(), new LoginService());
        });
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return btn;
    }
}
