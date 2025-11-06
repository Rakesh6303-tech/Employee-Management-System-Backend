package net.Devguides.ems_backend.controller;

import lombok.AllArgsConstructor;
import net.Devguides.ems_backend.dto.EmployeeDto;
import net.Devguides.ems_backend.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//RequestBody :Extract Json Http Request to EmployeeDto
// Marks this class as a REST controller that handles HTTP requests
@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
public class EmployeeController {

    //Build GET ALL EMployees REST API
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    // Inject EmployeeService dependency
    private final EmployeeService employeeService;

    // Add Employee REST API
    @PostMapping // Maps HTTP POST requests to this method
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        // Call service to save employee
        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);

        // Return saved employee with HTTP 201 (Created)
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    // Get Employee REST API
    @GetMapping("{id}") // Maps HTTP GET requests with an ID in the URL to this method
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId) {
        // Retrieve employee details by ID from the service
        EmployeeDto employeeDto = employeeService.getEmployeeById(employeeId);

        // Return the employee data with HTTP 200 (OK)
        return ResponseEntity.ok(employeeDto);
    }



    // Update Employee REST API
    @PutMapping("{id}") // Maps HTTP PUT requests with an ID in the URL to this method
    public ResponseEntity<EmployeeDto> updatedEmployee(
            @PathVariable("id") Long employeeId,      // Extracts the {id} from the URL
            @RequestBody EmployeeDto updatedEmployee  // Converts JSON request body into EmployeeDto
    ) {
        // Call service to update employee details
        EmployeeDto employeeDto = employeeService.updateEmployee(employeeId, updatedEmployee);

        // Return the updated employee data with HTTP 200 (OK)
        return ResponseEntity.ok(employeeDto);
    }

    // Build Delete Employee REST API
    // Return type   // Type
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId){
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok("Employee deleted successfully!.");
    }

}
