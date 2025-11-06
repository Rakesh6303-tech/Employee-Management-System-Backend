package net.Devguides.ems_backend.service.impl;

import lombok.AllArgsConstructor;
import net.Devguides.ems_backend.dto.EmployeeDto;
import net.Devguides.ems_backend.entity.Employee;
import net.Devguides.ems_backend.exception.ResourceNotFoundException;
import net.Devguides.ems_backend.mapper.EmployeeMappeer;
import net.Devguides.ems_backend.reposistory.EmployeeReposistory;
import net.Devguides.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

//This Annotation tells spring  conatiner to create spring bean for EmployeeServiceImpl class
@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    // GetAll
    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeReposistory.findAll();
        // Convert List of Employees Jpa entity int EmployeeDto
        return employees.stream().map((employee) -> EmployeeMappeer.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    //Inject Dependencies to EmployeeReposistory (Constructor) Dependencies
    private EmployeeReposistory employeeReposistory;

    // Create
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        // convert employeedto into employee entity
        Employee employee = EmployeeMappeer.mapToEmployee(employeeDto);

        Employee savedEmployee = employeeReposistory.save(employee);
        // Convert Saved EmployeeJpa Entity into EmployeeDto

        return EmployeeMappeer.mapToEmployeeDto(savedEmployee);
    }

    // GetByID
    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee  employee = employeeReposistory.findById(employeeId)
                // Created Lamda Expression
                .orElseThrow(() ->   // returns employee object
                        new ResourceNotFoundException("Employee is not exists with given id:" +employeeId));
        return EmployeeMappeer.mapToEmployeeDto(employee);
    }

   // Delete()
    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee = employeeReposistory.findById(employeeId).orElseThrow(
                // Lamda Expression
                () -> new ResourceNotFoundException("Employee is not exists with given id:"+employeeId)
        );

        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        // Save()--> it will save and update

        Employee updatedEmployeeObj = employeeReposistory.save(employee);

        return EmployeeMappeer.mapToEmployeeDto(updatedEmployeeObj);
    }
   // Delete
    @Override
    public void deleteEmployee(Long employeeId) {
        // if Employee Id is'nt there it will get Exception
        Employee employee = employeeReposistory.findById(employeeId).orElseThrow(
                () -> new ResourceNotFoundException("Employee is not exists with given id:"+employeeId)
        );

        employeeReposistory.deleteById(employeeId);
    }
    }

