package net.Devguides.ems_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Marks this exception with HTTP 404 (Not Found) status when thrown
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    // Thrown when a requested resource (e.g., employee ID) is not found in the database
    // Spring Boot automatically returns a 404 response with this message
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
