package com.vivek.springdatajpaquery.services;

import com.vivek.springdatajpaquery.entity.Employee;
import com.vivek.springdatajpaquery.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Cacheable(value = "users")
    public List<Employee> getEmployeeData() {
        System.out.println("get employees from DB : ");
        return employeeRepository.findAllEmployeesQuery();
    }

    public List<Employee> findEmployeesByDesignationAndActiveData(Boolean activeState, List<String> designationList) {
        return employeeRepository.findEmployeesByDesignationAndActiveData(activeState,designationList);
    }
    public int updateEmployeeState(Boolean activeState, List<Long> empIdList) {
        return employeeRepository.updateEmployeeStateByEmployeeId(activeState,empIdList);
    }

    public List<Employee> findEmployeesByDesignation(String designation) {
        return employeeRepository.findByDesignation(designation);
    }

    public List<Employee> findEmployeesByDesignationList(List<String> designationList){
        return employeeRepository.findByDesignationIn(designationList);
    }


    public List<Employee> findByNameNotIn(List<String> name){
        return employeeRepository.findByNameNotIn(name);
    }

    public List<Employee> findByActive(Boolean active){
        return employeeRepository.findByActive(active);
    }

}
