package view;

import controller.EmployeeController;
import model.Employee;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class EmployeeView extends JFrame {
    private JTextField txtMaNV;
    private JTextField txtHoTen;
    private JTextField txtGioiTinh;
    private JTextField txtSDT;
    private JTextField txtEmail;
    private JTextField txtDiaChi;
    private JTextField txtLuong;
    private JTextField txtChucVu;
    private JTable table;
    private DefaultTableModel model;
    private EmployeeController controller;

    public EmployeeView() {
        controller = new EmployeeController();
        setTitle("QUAN LY NHAN VIEN");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 10, 10));
 
        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtGioiTinh = new JTextField();
        txtSDT = new JTextField();
        txtEmail = new JTextField();
        txtDiaChi = new JTextField();
        txtLuong = new JTextField();
        txtChucVu = new JTextField();

        panel.add(new JLabel("Ma NV"));
        panel.add(txtMaNV);
        panel.add(new JLabel("Ho Ten"));
        panel.add(txtHoTen);
        panel.add(new JLabel("Gioi Tinh"));
        panel.add(txtGioiTinh);
        panel.add(new JLabel("SDT"));
        panel.add(txtSDT);
        panel.add(new JLabel("Email"));
        panel.add(txtEmail);
        panel.add(new JLabel("Dia Chi"));
        panel.add(txtDiaChi);
        panel.add(new JLabel("Luong"));
        panel.add(txtLuong);
        panel.add(new JLabel("Chuc Vu"));
        panel.add(txtChucVu);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Them");
        JButton btnUpdate = new JButton("Sua");
        JButton btnDelete = new JButton("Xoa");
        JButton btnRefresh = new JButton("Lam Moi");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        model = new DefaultTableModel();
        model.addColumn("Ma NV");
        model.addColumn("Ho Ten");
        model.addColumn("Gioi Tinh");
        model.addColumn("SDT");
        model.addColumn("Email");
        model.addColumn("Dia Chi");
        model.addColumn("Luong");
        model.addColumn("Chuc Vu");
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);


        loadData();

        btnAdd.addActionListener(e -> addEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnRefresh.addActionListener(e -> loadData());
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtMaNV.setText(model.getValueAt(row, 0).toString());
                txtHoTen.setText(model.getValueAt(row, 1).toString());
                txtGioiTinh.setText(model.getValueAt(row, 2).toString());
                txtSDT.setText(model.getValueAt(row, 3).toString());
                txtEmail.setText(model.getValueAt(row, 4).toString());
                txtDiaChi.setText(model.getValueAt(row, 5).toString());
                txtLuong.setText(model.getValueAt(row, 6).toString());
                txtChucVu.setText(model.getValueAt(row, 7).toString());
            }
        });
    }

    private void loadData() {
        model.setRowCount(0);
        List<Employee> list = controller.getAllEmployees();
        for (Employee emp : list) {
            model.addRow(new Object[] {
                    emp.getMaNV(),
                    emp.getHoTen(),
                    emp.getGioiTinh(),
                    emp.getSdt(),
                    emp.getEmail(),
                    emp.getDiaChi(),
                    emp.getLuong(),
                    emp.getChucVu()
            });
        }
    }

    private void addEmployee() {
        try {
            Employee emp = new Employee();
            emp.setMaNV(Integer.parseInt(txtMaNV.getText()));
            emp.setHoTen(txtHoTen.getText());
            emp.setGioiTinh(txtGioiTinh.getText());
            emp.setSdt(txtSDT.getText());
            emp.setEmail(txtEmail.getText());
            emp.setDiaChi(txtDiaChi.getText());
            emp.setLuong(Double.parseDouble(txtLuong.getText()));
            emp.setChucVu(txtChucVu.getText());
            emp.setNgaySinh(new java.util.Date());
            boolean result = controller.addEmployee(emp);
            if (result) {
                JOptionPane.showMessageDialog(this, "Them thanh cong");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Them that bai");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Loi du lieu");
        }
    }

    private void updateEmployee() {
        try {
            Employee emp = new Employee();
            emp.setMaNV(Integer.parseInt(txtMaNV.getText()));
            emp.setHoTen(txtHoTen.getText());
            emp.setGioiTinh(txtGioiTinh.getText());
            emp.setSdt(txtSDT.getText());
            emp.setEmail(txtEmail.getText());
            emp.setDiaChi(txtDiaChi.getText());
            emp.setLuong(Double.parseDouble(txtLuong.getText()));
            emp.setChucVu(txtChucVu.getText());
            boolean result = controller.updateEmployee(emp);
            if (result) {
                JOptionPane.showMessageDialog(this, "Cap nhat thanh cong");
                loadData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Loi cap nhat");
        }
    }

    private void deleteEmployee() {
        int maNV = Integer.parseInt(txtMaNV.getText());
        boolean result = controller.deleteEmployee(maNV);
        if (result) {
            JOptionPane.showMessageDialog(this, "Xoa thanh cong");
            loadData();
        }
    }
}

