package dao;

import config.DBConnection;
import model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        String sql = "SELECT * FROM NHANVIEN WHERE TRANGTHAI = 1";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setMaNV(rs.getInt("MANV"));
                emp.setHoTen(rs.getString("HOTEN"));
                emp.setGioiTinh(rs.getString("GIOITINH"));
                emp.setNgaySinh(rs.getDate("NGAYSINH"));
                emp.setSdt(rs.getString("SDT"));
                emp.setEmail(rs.getString("EMAIL"));
                emp.setDiaChi(rs.getString("DIACHI"));
                emp.setLuong(rs.getDouble("LUONG"));
                emp.setChucVu(rs.getString("CHUCVU"));

                list.add(emp);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insertEmployee(Employee emp) {

        String sql = "INSERT INTO NHANVIEN(MANV, HOTEN, GIOITINH, NGAYSINH, SDT, EMAIL, DIACHI, LUONG, CHUCVU) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, emp.getMaNV());
            ps.setString(2, emp.getHoTen());
            ps.setString(3, emp.getGioiTinh());
            ps.setDate(4, new java.sql.Date(emp.getNgaySinh().getTime()));
            ps.setString(5, emp.getSdt());
            ps.setString(6, emp.getEmail());
            ps.setString(7, emp.getDiaChi());
            ps.setDouble(8, emp.getLuong());
            ps.setString(9, emp.getChucVu());

            int rows = ps.executeUpdate();

            conn.close();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEmployee(Employee emp) {

        String sql = "UPDATE NHANVIEN SET HOTEN=?, GIOITINH=?, SDT=?, EMAIL=?, DIACHI=?, LUONG=?, CHUCVU=? WHERE MANV=?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, emp.getHoTen());
            ps.setString(2, emp.getGioiTinh());
            ps.setString(3, emp.getSdt());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getDiaChi());
            ps.setDouble(6, emp.getLuong());
            ps.setString(7, emp.getChucVu());
            ps.setInt(8, emp.getMaNV());

            int rows = ps.executeUpdate();

            conn.close();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
        public boolean deleteEmployee(int maNV) {

        String sql = "UPDATE NHANVIEN SET TRANGTHAI = 0 WHERE MANV = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, maNV);

            int rows = ps.executeUpdate();

            conn.close();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}