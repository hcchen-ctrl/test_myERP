package com.myerp.myerp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Entity
@Table(name = "employeeinfo")
@Data
public class employeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id") // ✅ 對應資料庫主鍵
    private Long employeeId;

    @Column(name = "email")
    private String email;

    @Column(name = "employee_name") // ✅ 明確指定欄位名稱
    private String employeeName;

    @Column(name = "employee_number")
    private String employeeNumber;

    @Column(name = "birthday")
    private LocalDate birthday;

    @Column(name = "entry_day")
    private LocalDate entryDay;

    @Column(name = "out_day")
    private LocalDate outDay;

    @Column(name = "mouth_pay")
    private String mouthPay;
}

