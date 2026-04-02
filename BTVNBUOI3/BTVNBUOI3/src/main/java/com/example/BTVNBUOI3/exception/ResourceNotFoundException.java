package com.example.BTVNBUOI3.exception;

public class ResourceNotFoundException extends AppException{
    public ResourceNotFoundException(String resource, String field, Object value){
        super(404,String.format("%s Khong tim thay voi %s: '%s'", resource,field,value));
    }
}
