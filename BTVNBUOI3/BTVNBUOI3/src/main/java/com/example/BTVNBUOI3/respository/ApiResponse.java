package com.example.BTVNBUOI3.respository;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;
    private LocalDate timestape;

    public ApiResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestape=LocalDate.now();
    }

    public ApiResponse(int code, String message) {
        this.code = code;
        this.message = message;
        this.timestape=LocalDate.now();
    }

    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(200, "Thanh cong", data);
    }

    public static <T> ApiResponse<T> create(T data){
        return new ApiResponse<>(201, "Tao thanh cong", data);
    }

    public static <T> ApiResponse<T> error(int code, String message){
        return new ApiResponse<>(code, message);
    }
}
