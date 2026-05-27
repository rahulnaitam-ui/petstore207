package com.petstoremain.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class PetDTO {

    @NotBlank(message = "Pet name required")
    private String petName;

    @NotBlank(message = "Pet type required")
    private String type;

    @Min(value = 1, message = "Age must be greater than 0")
    private int age;

    // Getters and Setters

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
