package com.exequt.eCommerce.common.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.HttpStatus;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(CartException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleCartException(CartException ex) {
        return ex.getMessage();
    }
	
	@ExceptionHandler(PaymentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handlePaymentException(PaymentException ex) {
        return ex.getMessage();
    }

}
