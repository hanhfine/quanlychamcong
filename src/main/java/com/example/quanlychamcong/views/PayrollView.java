package com.example.quanlychamcong.views;

import com.example.quanlychamcong.models.MonthlySalary;
import com.example.quanlychamcong.services.PayrollService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PayrollView extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private PayrollService service;
    private JTextField txtThang;

    public PayrollView() {
        this.service = new PayrollService();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Bảng Lương");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitle, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        JLabel lblThang = new JLabel("Tháng (MM/YYYY): ");
        txtThang = new JTextField(String.format("%02d/%d", LocalDate.now().getMonthValue(), LocalDate.now().getYear()), 10);
        
        JButton btnLoad = new JButton("Xem Bảng Lương");
        JButton btnCalculate = new JButton("Chốt Lương Tháng Này");

        topPanel.add(lblThang);
        topPanel.add(txtThang);
        topPanel.add(btnLoad);
        topPanel.add(btnCalculate);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Mã NV", "Họ Tên", "Tháng", "Lương Cơ Bản", "Phụ Cấp", "Thực Lĩnh", "Ngày Chốt"};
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

        btnLoad.addActionListener(e -> loadData());
        
        btnCalculate.addActionListener(e -> {
            String thang = txtThang.getText();
            int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn chốt lương cho tháng " + thang + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (service.calculatePayroll(thang)) {
                    JOptionPane.showMessageDialog(this, "Chốt lương thành công.");
                    loadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Có lỗi xảy ra hoặc bảng lương tháng này đã tồn tại.");
                }
            }
        });

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        String thang = txtThang.getText();
        List<MonthlySalary> list = service.getPayrollByMonth(thang);
        for (MonthlySalary ms : list) {
            tableModel.addRow(new Object[]{
                ms.getId(),
                ms.getNhanVienId(),
                ms.getHoTen(),
                ms.getThang(),
                ms.getTongLuongCoBan(),
                ms.getTongPhuCap(),
                ms.getThucLinhThang(),
                ms.getNgayChotLuong()
            });
        }
    }
}
