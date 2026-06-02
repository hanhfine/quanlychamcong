package com.example.quanlychamcong.models;

import lombok.Data;

@Data
public class EmployeesModel {
    private int employeeID;
    private String name;
    private String department;
    private String phoneNumbers;
    private String shiftType;
    private int totalShiftsToday;
    private String status;
}
