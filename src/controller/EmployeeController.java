package controller;

import dao.EmployeeDAO;
import model.Employee;

import java.util.List;

public class EmployeeController {

    private EmployeeDAO employeeDAO;

    public EmployeeController() {
        employeeDAO = new EmployeeDAO();
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    public boolean addEmployee(Employee emp) {
        return employeeDAO.insertEmployee(emp);
    }

    public boolean updateEmployee(Employee emp) {
        return employeeDAO.updateEmployee(emp);
    }

    public boolean deleteEmployee(int maNV) {
        return employeeDAO.deleteEmployee(maNV);
    }
}