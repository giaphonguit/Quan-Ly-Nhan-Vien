package view;

import model.Employee;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.List;

import controller.EmployeeController;

public class EmployeeView_test extends JFrame {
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

    public EmployeeView_test() {
        controller = new EmployeeController();

        // thiet lap Frame
        setTitle("Quan ly nhan vien");
        setSize(1000, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // tao panel nhap lieu
        txtMaNV = new JTextField();
        txtHoTen = new JTextField();
        txtGioiTinh = new JTextField();
        txtSDT = new JTextField();
        txtEmail = new JTextField();
        txtDiaChi = new JTextField();
        txtLuong = new JTextField();
        txtChucVu = new JTextField();

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(8, 2, 10, 10));

        infoPanel.add(new JLabel("Ma NV"));
        infoPanel.add(txtMaNV);
        infoPanel.add(new JLabel("Ho Ten"));
        infoPanel.add(txtHoTen);
        infoPanel.add(new JLabel("Gioi Tinh"));
        infoPanel.add(txtGioiTinh);
        infoPanel.add(new JLabel("SDT"));
        infoPanel.add(txtSDT);
        infoPanel.add(new JLabel("Email"));
        infoPanel.add(txtEmail);
        infoPanel.add(new JLabel("Dia Chi"));
        infoPanel.add(txtDiaChi);
        infoPanel.add(new JLabel("Luong"));
        infoPanel.add(txtLuong);
        infoPanel.add(new JLabel("Chuc Vu"));
        infoPanel.add(txtChucVu);

        // tao cac button
        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Them");
        JButton btnUpdate = new JButton("Sua");
        JButton btnDelete = new JButton("Xoa");
        JButton btnRefresh = new JButton("Lam Moi");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        // tao table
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

        // dua cac panel vao Frame
        this.setLayout(new BorderLayout());
        this.add(infoPanel, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);


        loadData();

        btnAdd.addActionListener(e -> addEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e)
            {
                int row = table.getSelectedRow();
                txtMaNV.setText(table.getValueAt(row, 0).toString());
                txtHoTen.setText(table.getValueAt(row, 1).toString());
                txtGioiTinh.setText(table.getValueAt(row, 2).toString());
                txtSDT.setText(table.getValueAt(row, 3).toString());
                txtEmail.setText(table.getValueAt(row, 4).toString());
                txtDiaChi.setText(table.getValueAt(row, 5).toString());
                txtLuong.setText(table.getValueAt(row, 6).toString());
                txtChucVu.setText(table.getValueAt(row, 7).toString());
            }

        });
        // thiet lap hien thi Frame
        setVisible(true);
    }

    public void loadData()
    {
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
    
    public void addEmployee()
    {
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
            emp.setNgaySinh(new Date());

            boolean result = controller.addEmployee(emp);
            if (result) {
                JOptionPane.showMessageDialog(this, "Them nhan vien thanh cong");
                loadData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Loi du lieu");
        }
    }

    public void deleteEmployee()
    {
        int row = table.getSelectedRow();
        int maNV = Integer.parseInt(table.getValueAt(row, 0).toString());
        boolean result = controller.deleteEmployee(maNV);
        if (result)
        {
            JOptionPane.showMessageDialog(this, "Xoa nhan vien thanh cong");
            loadData();
        }
    }

    public void updateEmployee()
    {
        try {
            Employee emp = new Employee();
            emp.setMaNV(Integer.parseInt(txtMaNV.getText()));
            emp.setHoTen(txtHoTen.getText());
            emp.setGioiTinh(txtGioiTinh.getText());
            emp.setSdt(txtSDT.getText());
            emp.setEmail(txtEmail.getText());
            emp.setDiaChi(Integer.parseInt(txtMaNV.getText()));
            emp.setLuong(Integer.parseInt(txtMaNV.getText()));
            emp.setChucVu(Integer.parseInt(txtMaNV.getText()));
            emp.setNgaySinh(new Date());

            );
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}

