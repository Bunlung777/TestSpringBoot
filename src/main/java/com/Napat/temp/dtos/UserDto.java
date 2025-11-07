package com.Napat.temp.dtos;

import jakarta.validation.constraints.NotBlank;

public class UserDto {
    //name,email
    private String name;

    @NotBlank(message = "Email is mandatory")
    private String email;

    public UserDto(String name,String email){
        this.name = name;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String setName(String name){
        return this.name = name;
    }

    public String setEmail(String email){
        return this.email = email;
    }
    

}
