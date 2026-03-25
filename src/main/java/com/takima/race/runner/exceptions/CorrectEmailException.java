package com.takima.race.runner.exceptions;

import java.util.concurrent.TimeoutException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CorrectEmailException extends RuntimeException{

	public CorrectEmailException(){
		super("Wrong email format");
	}
	
}
