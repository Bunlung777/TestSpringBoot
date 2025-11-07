package com.Napat.temp.dtos;

public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String message;

    public UserResponseDto(Long id, String name, String email, String message){
        this.id = id;
        this.name = name;
        this.email = email;
        this.message = message;
    }
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;

    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getMessage(){
        return message;
    }
    public void setMessage(String message){
        this.message = message;
    }
}
