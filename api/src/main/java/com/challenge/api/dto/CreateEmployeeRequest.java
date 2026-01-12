package com.challenge.api.dto;

/**
 * CreateEmployeeRequest defines what parameters should be present for a create employee request.
 * validation should be performed w/ jakarta or similar to ensure that all fields are present and the correct type
 * I tried using jakarta to do this, but I don't think the correct version of it is a dependency of the project
 */
public class CreateEmployeeRequest {

    private String firstName;
    private String lastName;
    private Integer age;
    private Integer salary;
    private String jobTitle;
    private String email;

    public CreateEmployeeRequest() {}

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
