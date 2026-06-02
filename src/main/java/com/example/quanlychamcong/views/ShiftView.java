package com.example.quanlychamcong.views;

import com.example.quanlychamcong.models.CaLamModel;
import com.example.quanlychamcong.services.ShiftService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ShiftView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private ShiftService service;

    public ShiftView() {
        this.service = new ShiftService();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Quản Lý Ca Làm");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitle, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        JButton btnAdd = new JButton("Thêm Ca Làm");
        JButton btnDelete = new JButton("Xóa Ca Làm");
        JButton btnRefresh = new JButton("Làm Mới");

        topPanel.add(btnAdd);
        topPanel.add(btnDelete);
        topPanel.add(btnRefresh);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Loại Ca", "Ngày Làm", "Giờ Bắt Đầu", "Giờ Kết Thúc", "Số Nhân Viên"};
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
        
        btnAdd.addActionListener(e -> showAddShiftDialog());

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn ca làm cần xóa.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa ca làm này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (service.deleteShift(id)) {
                    JOptionPane.showMessageDialog(this, "Xóa thành công.");
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại.");
                }
            }
        });

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<CaLamModel> shifts = service.getAllShifts();
        for (CaLamModel ca : shifts) {
            tableModel.addRow(new Object[]{
                ca.getCaId(), 
                ca.getLoaiCa(), 
                ca.getNgayLam(), 
                ca.getGioBatDau(), 
                ca.getGioKetThuc(), 
                ca.getSoNhanVien()
            });
        }
    }

    private void showAddShiftDialog() {
        JTextField txtLoaiCa = new JTextField();
        JTextField txtNgayLam = new JTextField(LocalDate.now().toString());
        JTextField txtGioBatDau = new JTextField("08:00");
        JTextField txtGioKetThuc = new JTextField("17:00");
        JTextField txtSoNhanVien = new JTextField("0");

        Object[] message = {
            "Loại Ca:", txtLoaiCa,
            "Ngày Làm (YYYY-MM-DD):", txtNgayLam,
            "Giờ Bắt Đầu (HH:MM):", txtGioBatDau,
            "Giờ Kết Thúc (HH:MM):", txtGioKetThuc,
            "Số Lượng Nhân Viên:", txtSoNhanVien
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Thêm Ca Làm", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                CaLamModel ca = new CaLamModel();
                ca.setLoaiCa(txtLoaiCa.getText());
                ca.setNgayLam(LocalDate.parse(txtNgayLam.getText()));
                ca.setGioBatDau(LocalTime.parse(txtGioBatDau.getText()));
                ca.setGioKetThuc(LocalTime.parse(txtGioKetThuc.getText()));
                ca.setSoNhanVien(Integer.parseInt(txtSoNhanVien.getText()));
                
                if (service.addShift(ca)) {
                    JOptionPane.showMessageDialog(this, "Thêm thành công.");
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Thêm thất bại.");
                }
            } catch (DateTimeParseException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng dữ liệu (Ngày, Giờ, Số).");
            }
        }
    }
}
