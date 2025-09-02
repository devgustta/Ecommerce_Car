package com.example.EcommerceCar.model.enume;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@AllArgsConstructor
@Getter
public enum ProfileUser {

    ADMIN(1,"ROLE_ADMIN"),
    USER(2,"ROLE_USER");

    private Integer code;
    private String description;

    public static ProfileUser toEnum(Integer code){

        if(Objects.isNull(code))
            return null;


        for(ProfileUser x: ProfileUser.values()){
            if(code.equals(x.code)){
                return x;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }

}
