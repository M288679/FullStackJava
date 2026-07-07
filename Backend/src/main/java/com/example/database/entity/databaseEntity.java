package com.example.database.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class databaseEntity {
    @Id
    @Min(value=3,message="id must have min of 3 numbers")
    @Max(value=10,message="id must be less than 10 numbers")
    private int id;
    @NotBlank(message="nmae must have three characters")
    @Size(min=3,max=20,message="User Name must have 3-20 characters")
    private String name;
    @NotBlank(message="department must have one character")
    @Size(min=3,max=20,message="department must have 3-20 characters")
    private String department;
    @Min(value=10,message="age should be minimum 10")
    @Max(value=60,message="age must be less than 60")
    private int age;
    @Min(value=7,message="cgpa should be minimum 7")
    private int cgpa;
    private String gender;
    private String password;
    public databaseEntity(
            @Min(value = 3, message = "id must have min of 3 numbers") @Max(value = 10, message = "id must be less than 10 numbers") int id,
            @NotBlank(message = "nmae must have three characters") @Size(min = 3, max = 20, message = "User Name must have 3-20 characters") String name,
            @NotBlank(message = "department must have one character") @Size(min = 3, max = 20, message = "department must have 3-20 characters") String department,
            @Min(value = 10, message = "age should be minimum 10") @Max(value = 60, message = "age must be less than 60") int age,
            @Min(value = 7, message = "cgpa should be minimum 7") int cgpa, String gender, String password) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
        this.cgpa = cgpa;
        this.gender = gender;
        this.password = password;
    }
    public databaseEntity() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getCgpa() {
        return cgpa;
    }
    public void setCgpa(int cgpa) {
        this.cgpa = cgpa;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
 
    
}