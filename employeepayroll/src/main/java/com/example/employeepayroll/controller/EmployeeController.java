
package com.example.employeepayroll.controller;

import com.example.employeepayroll.model.Employee;
import com.example.employeepayroll.model.EmployeeForm;
import com.example.employeepayroll.model.Manager;
import com.example.employeepayroll.model.Developer;
import com.example.employeepayroll.model.Intern;
import com.example.employeepayroll.service.EmployeeService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("employeeForm", new EmployeeForm());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("totalPayroll", employeeService.getTotalPayroll());

        return "index";
    }

    @PostMapping("/employees")
    public String addEmployee(@ModelAttribute EmployeeForm form) {

        Employee employee;

        switch (form.getType().toLowerCase()) {

            case "manager":
                employee = new Manager(
                        form.getName(),
                        form.getId(),
                        form.getBasicSalary(),
                        form.getBonus()
                );
                break;

            case "developer":
                employee = new Developer(
                        form.getName(),
                        form.getId(),
                        form.getHours(),
                        form.getHourlyRate()
                );
                break;

            case "intern":
                employee = new Intern(
                        form.getName(),
                        form.getId(),
                        form.getStipend()
                );
                break;

            default:
                throw new IllegalArgumentException("Invalid employee type");
        }

        employeeService.addEmployee(employee);

        return "redirect:/";
    }
}
