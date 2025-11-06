package net.Devguides.ems_backend.reposistory;

import net.Devguides.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
// Jpa Reppository has two parameters 1)Type of Entity 2) Type of parameter| Here we are provided Long(id in Employee.class) in 2nd para
public interface EmployeeReposistory extends JpaRepository<Employee,Long> {
   // "EMPR" extends "JPAR" will get good methods to perform CRUD Operations
}
