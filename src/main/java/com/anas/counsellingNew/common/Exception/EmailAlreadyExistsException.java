package com.anas.counsellingNew.common.Exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email){
        super("Email Already exists: "+email);
    }
}
