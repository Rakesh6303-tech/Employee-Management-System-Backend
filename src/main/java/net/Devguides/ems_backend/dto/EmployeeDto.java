package net.Devguides.ems_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//Note : This class used to Transfer Data From Client & Server
// When we Build RestFul API's Servers, we use "EDTO" as A Response for RestAPI's

//Note: The Json(Postman) Attributes must be same as DTO Attributes
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

}
