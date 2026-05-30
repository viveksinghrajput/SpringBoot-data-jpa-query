package com.vivek.springdatajpaquery.controller;

import com.vivek.springdatajpaquery.entity.Employee;
import com.vivek.springdatajpaquery.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/getEmployees")
    public List<Employee> getEmployees(){
        return employeeService.getEmployeeData();
    }

    @GetMapping("/findEmployeesByDesignationAndActiveData/{activeState}/{designationList}")
    public List<Employee> findEmployeesByDesignationAndActiveData(@PathVariable Boolean activeState,
                                                                  @PathVariable List<String> designationList){
        return  employeeService.findEmployeesByDesignationAndActiveData(activeState,designationList);
    }

    @PutMapping("/updateEmployeeState/{activeState}/{empIdList}")
    public int updateEmployeeState(@PathVariable Boolean activeState,
                                   @PathVariable List<Long> empIdList) {
        return employeeService.updateEmployeeState(activeState, empIdList);
    }

    @GetMapping("/findEmployeesByDesignation/{designation}")
    public List<Employee> findEmployeesByDesignation(@PathVariable String designation){
        return  employeeService.findEmployeesByDesignation(designation);
    }

    @GetMapping("/findEmployeesByDesignationList/{designationList}")
    public List<Employee> findEmployeesByDesignationList(@PathVariable List<String> designationList){
        return  employeeService.findEmployeesByDesignationList(designationList);
    }

    @GetMapping("/findByNameNotIn/{nameList}")
    public List<Employee> findByNameNotIn(@PathVariable List<String> nameList){
        return employeeService.findByNameNotIn(nameList);
    }

    @GetMapping("/findByStatus/{status}")
    public List<Employee> findByActive(@PathVariable Boolean status){
        return employeeService.findByActive(status);
    }

}
