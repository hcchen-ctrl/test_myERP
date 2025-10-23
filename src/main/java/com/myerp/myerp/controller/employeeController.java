package com.myerp.myerp.controller;

import com.myerp.myerp.dto.employeeDto;
import com.myerp.myerp.service.employeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api/user/em")
public class employeeController {

    @Autowired
    private employeeService employeeService;

    // 顯示新增員工畫面
    @GetMapping("/employee")
    public String showEmployee() {
        return "employee";
    }

    // 顯示新增員工畫面
    @GetMapping("/employeeIn")
    public String showEmployeeIn(Model model) {
        model.addAttribute("employeeInfo", new employeeDto());
        return "employeeIn";
    }

    // 新增員工
    @PostMapping("/employeeIn")
    public String addEmployee(@ModelAttribute("employeeInfo") employeeDto employeeDto,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        System.out.println(">>> 已進入 addEmployee()");
        System.out.println("employeeName = " + employeeDto.getEmployeeName());
        System.out.println("email = " + employeeDto.getEmail());

        try {
            employeeService.entryEmployee(employeeDto);
            model.addAttribute("successMessage", "新增成功！");
            return "employeeIn";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", e.getMessage());
            return "employeeIn";
        }
    }
}
