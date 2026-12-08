
package com.hotelbooking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class AccessDeniedExceptionHandler {

    @ExceptionHandler(AccessDeniedException.class)
    public ModelAndView handleAccessDeniedException(
            AccessDeniedException exception) {

        ModelAndView modelAndView =
            new ModelAndView("error/access-denied");

        modelAndView.setStatus(HttpStatus.FORBIDDEN);

        return modelAndView;
    }
}
