package com.demo.test_ss3.controller;

import com.demo.test_ss3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
@Controller
@RequestMapping({"/","employees"})
public class EmployeeController {
    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "An Hải Dũng", "Đào tạo", 18000));
        list.add(new Employee(2, "Nguễn Huy Hoàn", "Đi về", 8900));
        list.add(new Employee(3, "Hà Thị Minh Trang", "Hợp tác", 36000));
        model.addAttribute("employeeList", list);
        return "employee-list";
    }
}
