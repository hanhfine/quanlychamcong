package com.example.quanlychamcong.views;

import com.example.quanlychamcong.models.AttendanceModel;
import com.example.quanlychamcong.services.AttendanceService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AttendanceView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private AttendanceService service;

    public AttendanceView() {
        this.service = new AttendanceService();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Chấm Công & Lịch Sử");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitle, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        JButton btnCheckIn = new JButton("Chấm Công Vào");
        JButton btnCheckOut = new JButton("Chấm Công Ra");
        JButton btnRefresh = new JButton("Làm Mới");

        topPanel.add(btnCheckIn);
        topPanel.add(btnCheckOut);
        topPanel.add(btnRefresh);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Mã NV", "Họ Tên", "Chức Vụ", "Giờ Vào", "Giờ Ra", "Trạng Thái"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> loadData());
        
        btnCheckIn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            if (service.checkIn(id)) {
                JOptionPane.showMessageDialog(this, "Chấm công vào thành công.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Có lỗi xảy ra.");
            }
        });

        btnCheckOut.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            if (service.checkOut(id)) {
                JOptionPane.showMessageDialog(this, "Chấm công ra thành công.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Có lỗi xảy ra.");
            }
        });

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<AttendanceModel> list = service.getAttendanceToday();
        for (AttendanceModel am : list) {
            tableModel.addRow(new Object[]{
                am.getNhanVienId(), 
                am.getHoTen(), 
                am.getChucVu(), 
                am.getGioVao() != null ? am.getGioVao().toString() : "--:--", 
                am.getGioRa() != null ? am.getGioRa().toString() : "--:--", 
                am.getTrangThai()
            });
        }
    }
}
