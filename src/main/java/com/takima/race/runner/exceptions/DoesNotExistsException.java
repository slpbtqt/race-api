package com.takima.race.runner.exceptions;

import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DoesNotExistsException extends RuntimeException {

	public DoesNotExistsException(){
		super("The ressources researched was not found");
	}
}
