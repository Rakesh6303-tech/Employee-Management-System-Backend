package net.Devguides.ems_backend.mapper;

import net.Devguides.ems_backend.dto.EmployeeDto;
import net.Devguides.ems_backend.entity.Employee;

public class EmployeeMappeer {
    // It will map Jpa Entity into EmployeeDto & Transfer Data from Client to Server
    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    // Created employeeDto into Employee
    public static Employee mapToEmployee(EmployeeDto employeeDto){
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }

}
