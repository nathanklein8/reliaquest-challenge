package com.challenge.api.data;

import com.challenge.api.model.Employee;
import com.challenge.api.model.MyEmployee;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

/**
 * This is a mock persistence layer, makes the API have state which is bad,
 * Should actually be interfacing with a database, but this is good enough to demo
 * the other routes.
 */
@Repository
public class MockEmployeeRepository {

    private final Map<UUID, Employee> employees = new ConcurrentHashMap<>();

    public MockEmployeeRepository() {
        // create 3 hard coded employees to start with for trying out the API
        Employee e1 = new MyEmployee("Klein", "Nathan", 90000, 21, "10x engineer", "neklein3@gmail.com");
        store(e1);
        Employee e2 = new MyEmployee("Smith", "John", 100000, 45, "Project Manager", "john.smith@gmail.com");
        store(e2);
        Employee e3 = new MyEmployee("Doe", "Jane", 110000, 30, "Product Designer", "jane.doe@gmail.com");
        store(e3);
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Optional<Employee> findByUuid(UUID uuid) {
        return Optional.ofNullable(employees.get(uuid));
    }

    public void store(Employee employee) {
        employees.put(employee.getUuid(), employee);
    }
}
