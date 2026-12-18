package org.soroth.procuctapi.common.exception;


// exception used when resource already exist
public class ResourceAlreadyExistException extends   RuntimeException{
    public ResourceAlreadyExistException(String message){
        super(message);
    }
}
