package com.shivamsrivastav.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite Node: Department.
 *
 * @author Shivam Srivastav
 */
public class Department implements Employee {
    private List<Employee> employeeList = new ArrayList<>();
    private String name;

    public Department(String name) {
        this.name = name;
    }

    public void addEmployee(Employee emp) {
        employeeList.add(emp);
    }

    public void removeEmployee(Employee emp) {
        employeeList.remove(emp);
    }

    @Override
    public void showDetails() {
        System.out.println("\nDepartment: " + name);
        for (Employee emp : employeeList) {
            emp.showDetails();
        }
    }
}
