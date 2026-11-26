package org.EM.service;

import org.EM.dto.EmployeeRequest;
import org.EM.entity.Employee;
import org.EM.exception.ResourceNotFoundException;
import org.EM.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    public List<Employee> getAllEmployees(){
       return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id: "+id));

    }

    public Employee createEmployee(EmployeeRequest employeeRequest){
        Employee employee = new Employee();
        employee.setName(employeeRequest.getName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setDesignation(employeeRequest.getDesignation());
        employee.setSalary(employeeRequest.getSalary());
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id,EmployeeRequest employeeRequest){
        Employee employee =getEmployeeById(id);
        employee.setName(employeeRequest.getName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setDesignation(employeeRequest.getDesignation());
        employee.setSalary(employeeRequest.getSalary());
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id){
        getEmployeeById(id);
        employeeRepository.deleteById(id);
    }

}
