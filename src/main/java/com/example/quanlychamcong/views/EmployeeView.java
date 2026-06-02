package com.example.quanlychamcong.views;

import com.example.quanlychamcong.models.NhanVien;
import com.example.quanlychamcong.services.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private EmployeeService service;

    public EmployeeView() {
        this.service = new EmployeeService();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Quản Lý Nhân Viên");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitle, BorderLayout.NORTH);

        // Center Content
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // Buttons
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        JButton btnAdd = new JButton("Thêm Nhân Viên");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnRefresh = new JButton("Làm Mới");

        topPanel.add(btnAdd);
        topPanel.add(btnEdit);
        topPanel.add(btnDelete);
        topPanel.add(btnRefresh);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Họ Tên", "Số Điện Thoại", "Chức Vụ"};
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

        // Action Listeners
        btnRefresh.addActionListener(e -> loadData());
        
        btnAdd.addActionListener(e -> showAddEmployeeDialog());
        
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần sửa.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            showEditEmployeeDialog(id);
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên cần xóa.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa nhân viên này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (service.deleteEmployee(id)) {
                    JOptionPane.showMessageDialog(this, "Xóa thành công.");
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại.");
                }
            }
        });

        // Initial Data Load
        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<NhanVien> employees = service.getAllEmployees();
        for (NhanVien nv : employees) {
            tableModel.addRow(new Object[]{nv.getId(), nv.getHoTen(), nv.getSoDienThoai(), nv.getChucVu()});
        }
    }

    private void showAddEmployeeDialog() {
        JTextField txtHoTen = new JTextField();
        JTextField txtSoDienThoai = new JTextField();
        JTextField txtChucVu = new JTextField();

        Object[] message = {
            "Họ Tên:", txtHoTen,
            "Số Điện Thoại:", txtSoDienThoai,
            "Chức Vụ:", txtChucVu
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Thêm Nhân Viên", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            NhanVien nv = new NhanVien();
            nv.setHoTen(txtHoTen.getText());
            nv.setSoDienThoai(txtSoDienThoai.getText());
            nv.setChucVu(txtChucVu.getText());
            
            if (service.addEmployee(nv)) {
                JOptionPane.showMessageDialog(this, "Thêm thành công.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại.");
            }
        }
    }

    private void showEditEmployeeDialog(int id) {
        NhanVien nv = service.getAllEmployees().stream().filter(e -> e.getId() == id).findFirst().orElse(null);
        if (nv == null) return;

        JTextField txtHoTen = new JTextField(nv.getHoTen());
        JTextField txtSoDienThoai = new JTextField(nv.getSoDienThoai());
        JTextField txtChucVu = new JTextField(nv.getChucVu());

        Object[] message = {
            "Họ Tên:", txtHoTen,
            "Số Điện Thoại:", txtSoDienThoai,
            "Chức Vụ:", txtChucVu
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Sửa Nhân Viên", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            nv.setHoTen(txtHoTen.getText());
            nv.setSoDienThoai(txtSoDienThoai.getText());
            nv.setChucVu(txtChucVu.getText());
            
            if (service.updateEmployee(nv)) {
                JOptionPane.showMessageDialog(this, "Sửa thành công.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Sửa thất bại.");
            }
        }
    }
}
