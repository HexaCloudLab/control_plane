package com.hexacloud.control.plane.exceptions;

public class InvalidCredentialException extends RuntimeException{
    public InvalidCredentialException() {
        super("Invalid credentials");
    }
    
}
