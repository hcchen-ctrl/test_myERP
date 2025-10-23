package com.myerp.myerp.service;

import com.myerp.myerp.dto.employeeDto;
import com.myerp.myerp.entity.employeeEntity;
import com.myerp.myerp.repository.employeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class employeeService {
    @Autowired
    private employeeRepository employeeRepository;

    public employeeEntity entryEmployee(employeeDto employeeDto) {
        System.out.println(">>> 正在新增員工：" + employeeDto.getEmail());

        // 先檢查員編是否重複
        if (employeeRepository.existsByEmployeeNumber(employeeDto.getEmployeeNumber())) {
            System.out.println("⚠ 員工編號重複：" + employeeDto.getEmployeeNumber());
            throw new RuntimeException("員工編號已存在，請重新輸入！");
        } else if (employeeRepository.existsByEmail(employeeDto.getEmail())) {
            System.out.println("⚠ 員工帳號重複：" + employeeDto.getEmployeeNumber());
            throw new RuntimeException("員工帳號重複已存在，請重新輸入！");

        }

        // 建立 entity 並設定欄位
        employeeEntity employee = new employeeEntity();
        employee.setEmployeeName(employeeDto.getEmployeeName());
        employee.setBirthday(employeeDto.getBirthday());
        employee.setEmail(employeeDto.getEmail());
        employee.setEmployeeNumber(employeeDto.getEmployeeNumber());
        employee.setEntryDay(employeeDto.getEntryDay());
        employee.setMouthPay(employeeDto.getMouthPay());
        employee.setOutDay(employeeDto.getOutDay());

        // 儲存並回傳
        return employeeRepository.save(employee);
    }

}
