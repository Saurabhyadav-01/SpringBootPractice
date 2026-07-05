package com.Ecommerce.sky.StudentDto;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;

public class ExceptionResponseDto {
//    JAB KOLI ERROR AATA HAI TOH USKO BEAUTIFULLY CLIENT KO SHOW KARNE KE LIYE

    private LocalDateTime timestamp;
    private int statusCode;

//    REASON-PHRASE ("NOT FOUND")
    private String error;
    private String message;

//    PATH HAME DIRECTLY NHI MILEGA USKE LIYE HTTPSERVLETREQUEST KI HELP LENA PADEGA
    private String path;

    public ExceptionResponseDto(LocalDateTime timestamp, int statusCode, String error, String message, String path) {
        this.timestamp = timestamp;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
//        HttpServletRequest(OBJ) .getRequestURI
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
