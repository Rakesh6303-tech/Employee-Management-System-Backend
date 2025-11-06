package net.Devguides.ems_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor // for All Parameterized Constructor
@NoArgsConstructor  // To Specify a Class as a JPA Entity
@Entity
@Table(name="employees") // Specify Table Name, Hibernate successfully  created employee table in DB
public class Employee {
    @Id
    // Primary Key  |Strategy to Automatically increase pk
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="first_name") // If you'nt specify column JPA provide Default Field Name called firstName.
    private String firstName;
    @Column(name="last_name")
    private String lastName;
    @Column(name="email_id", nullable = false,unique = true)
    private String email;
}
