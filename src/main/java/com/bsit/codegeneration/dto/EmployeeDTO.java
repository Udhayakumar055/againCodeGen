package com.bsit.codegeneration.dto;

import java.time.LocalDateTime;

public class EmployeeDTO {

    private Long empID;

    private String name;

    private java.time.LocalDateTime dateOfBirth;

    private Long salary;

    private String isActive;

    private String gender;

    private String bio;

    private Long rating;

    private java.time.LocalDateTime createdAt;

    private String phoneNumber;

    public Long getEmpID() {
        return empID;
    }

    public void setEmpID(Long empID) {
        this.empID = empID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public java.time.LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(java.time.LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Long getRating() {
        return rating;
    }

    public void setRating(Long rating) {
        this.rating = rating;
    }

    public java.time.LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(java.time.LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public static class Builder {

        private EmployeeDTO instance = new EmployeeDTO();;

        public Builder empID(Long empID) {
            instance.setEmpID(empID);
            return this;
        }

        public Builder name(String name) {
            instance.setName(name);
            return this;
        }

        public Builder dateOfBirth(java.time.LocalDateTime dateOfBirth) {
            instance.setDateOfBirth(dateOfBirth);
            return this;
        }

        public Builder salary(Long salary) {
            instance.setSalary(salary);
            return this;
        }

        public Builder isActive(String isActive) {
            instance.setIsActive(isActive);
            return this;
        }

        public Builder gender(String gender) {
            instance.setGender(gender);
            return this;
        }

        public Builder bio(String bio) {
            instance.setBio(bio);
            return this;
        }

        public Builder rating(Long rating) {
            instance.setRating(rating);
            return this;
        }

        public Builder createdAt(java.time.LocalDateTime createdAt) {
            instance.setCreatedAt(createdAt);
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            instance.setPhoneNumber(phoneNumber);
            return this;
        }

        public EmployeeDTO build() {
            return instance;
        }
    }
}
