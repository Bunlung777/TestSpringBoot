package com.Napat.temp.dtos;

import jakarta.validation.constraints.NotBlank;

public class RegisterDto {
    //name,email,password
    @NotBlank(message="Name is requried")
    private String name;
    @NotBlank(message="Email is Requried")
    private String email;
    @NotBlank(message="Password is Requried")
    private String password;

    public RegisterDto(String name,String email,String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getPassword(){
        return password;
    }

    public String setName(String name){
        return this.name = name;
    }

    public String setEmail(String email){
        return this.email = email;
    }

    public String setPassword(String password){
        return this.password = password;
    }

}