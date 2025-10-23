package com.myerp.myerp.dto;

import java.time.LocalDate;

public class employeeDto {
    private String email;
    private String employeeName;
    private String employeeNumber;
    private LocalDate birthday;
    private LocalDate entryDay;
    private LocalDate outDay;
    private String mouthPay;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public LocalDate getEntryDay() {
        return entryDay;
    }

    public void setEntryDay(LocalDate entryDay) {
        this.entryDay = entryDay;
    }

    public LocalDate getOutDay() {
        return outDay;
    }

    public void setOutDay(LocalDate outDay) {
        this.outDay = outDay;
    }

    public String getMouthPay() {
        return mouthPay;
    }

    public void setMouthPay(String mouthPay) {
        this.mouthPay = mouthPay;
    }
}
