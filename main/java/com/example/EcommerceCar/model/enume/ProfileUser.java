package com.example.EcommerceCar.model.enume;


import java.util.Objects;


public enum ProfileUser {

    ADMIN(1,"ROLE_ADMIN"),
    USER(2,"ROLE_USER");

    private final Integer code;
    private final String description;

    // construtor privado (implícito no enum)
    ProfileUser(Integer code, String description){
        this.code = code;
        this.description = description;
    }

    public static ProfileUser toEnum(Integer code){
        if (Objects.isNull(code))
            return null;

        for(ProfileUser x : ProfileUser.values()){
            if(code.equals(x.code)){
                return x;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }

    public int getCode(){
        return code;
    }

    public String getDescription() {
        return description;
    }
}
