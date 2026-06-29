package com.DB.demo.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
public class Tracker {
    @Id
    @GeneratedValue
    int id;
    @NotBlank
    String name;
    String batch;
    @Email
    String email;
    @Pattern(regexp = "^[6-9]\\d{9}$")
    String moblie;
}

//        | Validation      | Purpose                   | Example   |
//        | :---            | :---                      | :---      |
//        | `@NotNull`      | Value cannot be `null`    | `@NotNull Integer age;` |
//        | `@NotBlank`     | String cannot be `null`, empty, or only spaces | `@NotBlank String name;` |
//        | `@NotEmpty`     | Cannot be `null` or empty | `@NotEmpty List<String> skills;` |
//        | `@Size`         | Minimum and maximum length/size | `@Size(min = 3, max = 20)` |
//        | `@Email`        | Valid email format | `@Email String email;` |
//        | `@Pattern`      | Custom regex validation | Mobile, PAN, Aadhaar, Password |
//        | `@Min`          | Minimum numeric value | `@Min(18)` |
//        | `@Max`          | Maximum numeric value | `@Max(60)` |
//        | `@Positive`     | Must be greater than 0 | `@Positive double salary;` |
//        | `@PositiveOrZero| Must be ≥ 0 | `@PositiveOrZero int experience;` |
//        | `@Negative`     | Must be less than 0 | `@Negative int temperature;` |
//        | `@NegativeOrZero| Must be ≤ 0 | `@NegativeOrZero int balance;` |
//        | `@Past`         | Date must be in the past | Date of Birth |
//        | `@PastOrPresent | Past or today | Joining Date |
//        | `@Future`       | Date must be in the future | Expiry Date |
//        | `@FutureOrPresent | Today or future | Event Date |