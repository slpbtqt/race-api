package com.takima.race.runner.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)public class AlreadyRegisteredException extends RuntimeException {
	public AlreadyRegisteredException(Long runnerId){
		super("Runner with the id"+ runnerId+ "is already registered to this course !");
	}
}
