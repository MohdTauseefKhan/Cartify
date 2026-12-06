package in.mtk.cartify.exception;


import in.mtk.cartify.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException e,
                                                                      HttpServletRequest request){
        Map<String,String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors()
                .forEach(er->errors.put(er.getField(),er.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value())
                .body(ErrorResponse.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.name())
                        .path(request.getRequestURI())
                        .fieldErrors(errors)
                        .timeStamp(LocalDateTime.now())
                        .message("Validation Failed")
                        .build());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException e, HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value())
                .body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.NOT_FOUND.name())
                        .message(e.getMessage())
                        .status(HttpStatus.NOT_FOUND.value())
                        .build()
                );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException e,
                                                                      HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value())
                .body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.BAD_REQUEST.name())
                        .message("Invalid Input Type")
                        .status(HttpStatus.BAD_REQUEST.value())
                        .build()
                );
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleResourceAlreadyExists(ResourceAlreadyExistsException e,
                                                                     HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.CONFLICT.value())
                .body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.CONFLICT.name())
                        .message(e.getMessage())
                        .status(HttpStatus.CONFLICT.value())
                        .build()
                );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflict(ConflictException e,
                                                        HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.CONFLICT.value())
                .body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.CONFLICT.name())
                        .message(e.getMessage())
                        .status(HttpStatus.CONFLICT.value())
                        .build()
                );
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                ErrorResponse.builder()
                        .message("Incorrect Email Or Password")
                        .build()
        );
    }

    @ExceptionHandler(InvalidQuantityRequest.class)
    public ResponseEntity<ErrorResponse> handleConflict(InvalidQuantityRequest e,
                                                        HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.BAD_REQUEST.name())
                        .message(e.getMessage())
                        .status(HttpStatus.BAD_REQUEST.value())
                        .build()
                );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleSQLException(DataIntegrityViolationException e){

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ErrorResponse.builder()
                        .timeStamp(LocalDateTime.now())
                        .error(HttpStatus.CONFLICT.name())
                        .message("The request could not be completed due to a data integrity conflict.")
                        .status(HttpStatus.CONFLICT.value())
                        .build()
                );
    }
}
