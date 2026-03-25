package com.takima.race.runner.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class MaxRunnerException extends RuntimeException {

	public MaxRunnerException(){
		super("The race is full!");
	}

	
}
