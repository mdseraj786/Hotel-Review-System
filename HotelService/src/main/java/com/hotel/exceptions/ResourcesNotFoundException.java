package com.hotel.exceptions;

public class ResourcesNotFoundException extends RuntimeException{
    public ResourcesNotFoundException(){
        super("Resource not found on server !!");
    }
    public ResourcesNotFoundException(String message){
        super(message);
    }

}
