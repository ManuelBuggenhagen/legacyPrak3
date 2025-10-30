package controller.datasource;

import datamodel.employee.Employee;

public class JSONDataSource implements DataSource {

    private String jsonFilePath;

    private JSONDataSource(String jsonFilePath) {
        this.jsonFilePath = jsonFilePath;
    }

    public static JSONDataSource createJSONDataSource(String jsonFilePath) {
        return new JSONDataSource(jsonFilePath);
    }


    @Override
    public void loadAllEmployees() {

    }

    @Override
    public void loadEmployee(Employee employee) {

    }

    @Override
    public void deleteEmployee(Employee employee) {

    }

    @Override
    public void updateEmployee(Employee employee) {

    }

    @Override
    public void addEmployee(Employee employee) {

    }
}
