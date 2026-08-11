package com.lovable.lovable.exceptionHandler;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class ApiError {
     Instant timeStamp;
     HttpStatus httpStatus;
     String message;
     Map<String, String> errors;

     public ApiError(String message,HttpStatus status){
         this.errors=null;
         this.message= message;
         this.httpStatus=status;
         this.timeStamp =Instant.now();
     }
    public ApiError(HttpStatus status,String message){
        this.errors=null;
        this.message= message;
        this.httpStatus=status;
        this.timeStamp =Instant.now();
    }
     public ApiError (String message,HttpStatus status,Map<String,String> errors){
         this.errors=errors;
         this.message= message;
         this.httpStatus=status;
         this.timeStamp =Instant.now();
     }
}
