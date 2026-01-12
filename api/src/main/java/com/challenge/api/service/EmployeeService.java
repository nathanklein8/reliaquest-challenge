package com.challenge.api.service;

import com.challenge.api.data.MockEmployeeRepository;
import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.MyEmployee;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Service Layer, define functions for the endpoint definitions to call to keep controller simple
 */
@Service
public class EmployeeService {

    private final MockEmployeeRepository repository;

    public EmployeeService(MockEmployeeRepository repository) {
        this.repository = repository;
    }

    /**
     * get all employees saved in the persistence layer
     * @return list of all employees
     */
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    /**
     * search persistence layer for a user with given UUID, throw 404 exception if UUID not found
     * @param uuid UUID to look for
     * @return Employee w/ given UUID if it exists
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        return repository.findByUuid(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    /**
     * save an employee to the persistence layer
     * @param requestBody employee info, of type CreateEmployeeRequest
     * @return newly created employee
     */
    public Employee createEmployee(CreateEmployeeRequest requestBody) {
        Employee newEmployee = new MyEmployee(
                requestBody.getLastName(), // these could be null right now w/o validation
                requestBody.getFirstName(),
                requestBody.getSalary(),
                requestBody.getAge(),
                requestBody.getJobTitle(),
                requestBody.getEmail());
        repository.store(newEmployee);
        return newEmployee;
    }
}
