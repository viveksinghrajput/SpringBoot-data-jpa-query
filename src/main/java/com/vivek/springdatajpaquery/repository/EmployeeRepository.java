package com.vivek.springdatajpaquery.repository;

import com.vivek.springdatajpaquery.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    //JPQL (Java Persistence Query Language)
    @Query("select e from Employee e")
    List<Employee> findAllEmployeesQuery();

    //JPQL (Java Persistence Query Language)
    @Query("select e from Employee e where e.active=:activeState and e.designation in :designationList")
    List<Employee> findEmployeesByDesignationAndActiveData(@Param("activeState") Boolean activeState
            , @Param("designationList") List<String> designationList);

    //Native SQL Query
    @Modifying
    @Query("update Employee e set e.active= ?1 where e.empId in ?2")
    int updateEmployeeStateByEmployeeId(Boolean activeState, List<Long> empIdList);

    List<Employee> findByDesignation(String designation);

    List<Employee> findByDesignationIn(List<String> designationList);

    List<Employee> findByNameNotIn(List<String> names);

    List<Employee> findByActive(Boolean active);
}
