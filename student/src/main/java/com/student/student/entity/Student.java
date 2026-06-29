package com.student.student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
public class Student
{
    @Id
    @GeneratedValue
    int id;
    @NotBlank
    String name;
    @Email
    String email;
    @Pattern(regexp = "^[6-9]\\d{9}$")
    String moblie;
    @NotEmpty
    String Department;
    @NotEmpty
    String Batch;
    @NotEmpty
    String Skill;
    @NotEmpty
    String Placement_Status;


}
