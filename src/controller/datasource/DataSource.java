package controller.datasource;

import datamodel.employee.Employee;

public interface DataSource {
    public abstract void loadAllEmployees();
    public abstract void loadEmployee(Employee employee);
    public abstract void deleteEmployee(Employee employee);
    public abstract void updateEmployee(Employee employee);
    public abstract void addEmployee(Employee employee);
}
