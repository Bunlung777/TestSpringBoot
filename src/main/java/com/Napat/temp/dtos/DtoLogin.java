package com.Napat.temp.dtos;

import jakarta.validation.constraints.NotBlank;

public class DtoLogin {
    @NotBlank(message="Email is requried")
    private String email;
    @NotBlank(message="Password is requried")
    private String password;

    public DtoLogin(String email, String password){
        this.email = email;
        this.password = password;
    }

    public String getEmail(){
        return email;
    }

    public String getPassword(){
        return password;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setPassword(String password){
        this.password = password;
    }
    
}
