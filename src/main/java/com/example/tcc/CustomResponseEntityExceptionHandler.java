package com.example.tcc;

import com.example.tcc.exception.HandleRuntimeException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;
import java.util.function.Function;

@ControllerAdvice
public class CustomResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    private <T extends Exception> ApiError getApiError(HttpStatus httpStatus, T exception) {
        return getApiError(httpStatus, exception, Exception::getLocalizedMessage);
    }

    private <T extends Exception> ApiError getApiError(HttpStatus httpStatus, T exception, Function<T, String> function) {
        ApiError apiError = new ApiError();
        apiError.setStatus(httpStatus.value());
        apiError.setType(exception.getClass().getSimpleName());
        apiError.setMessage(function.apply(exception));
        apiError.setTimestamp(new Date());
        return apiError;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleException(HttpServletRequest request, Exception exception) {
        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiError apiError = getApiError(httpStatus, exception);
        return ResponseEntity.status(httpStatus).body(apiError);
    }

    @ExceptionHandler(HandleRuntimeException.class)
    public ResponseEntity<ApiError> handleException(HttpServletRequest request, HandleRuntimeException exception) {
        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        ApiError apiError = getApiError(httpStatus, exception);
        return ResponseEntity.status(httpStatus).body(apiError);
    }

}
