package com.jeremiahsihombing.terraloom.terraloomcmsapi.configuration.handler;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.exception.ConflictException;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.util.ResponseUtil;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.util.NoSuchElementException;

@ControllerAdvice
public class ErrorHandler {

    private static final Logger logger = LoggerFactory.getLogger(ErrorHandler.class);

    @Autowired
    private ResponseUtil responseUtil;

    // 01 : Resource Not Found
    // 02 : Authentication Failed
    // 03 : Access Denied
    // 04 : Validation failed
    // 05 : Conflict Resource
    // 99 : Unexpected Error

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<GeneralResponse<String>> handleNoSuchElement(RuntimeException e) {
        logger.error("Data Process Exception :  {}", e.getLocalizedMessage());
        return responseUtil.sendErrorResponse("01","Resource Not Found", 404);
    }

    @ExceptionHandler({
            BadCredentialsException.class,
            AuthenticationException.class,
            UsernameNotFoundException.class})
    public ResponseEntity<GeneralResponse<String>> handleAuthFailed(RuntimeException e) {
        logger.error("Auth Failed Exception :  {}", e.getLocalizedMessage());
        return responseUtil.sendErrorResponse("02","Authentication Failed", 401);
    }

    @ExceptionHandler({
            LockedException.class,
            DisabledException.class,
            AccessDeniedException.class,
            AccountExpiredException.class,
            CredentialsExpiredException.class,
            JwtException.class,
            ExpiredJwtException.class,
            MalformedJwtException.class
    })
    public ResponseEntity<GeneralResponse<String>> handleAccessDenied(RuntimeException e) {
        logger.error("Access Denied Exception :  {}", e.getLocalizedMessage());
        return responseUtil.sendErrorResponse("03","Access Denied", 403);
    }

    // Catch-all for unexpected exceptions
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<GeneralResponse<String>> handleConflictException(ConflictException e) {
        logger.error("Resource Conflicted occurred : {}", e.getLocalizedMessage());
        return responseUtil.sendErrorResponse("05","Resource Conflicted", 409);
    }

    // Catch-all for unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GeneralResponse<String>> handleGenericException(Exception e) {
        logger.error("Unexpected error occurred : {}", e.getLocalizedMessage());
        return responseUtil.sendErrorResponse("99","An unexpected error occurred. Please try again later", 500);
    }

}
