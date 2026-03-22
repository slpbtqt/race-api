package com.takima.race.runner.services;

import com.takima.race.runner.entities.Registration;
import com.takima.race.runner.entities.Runner;
import com.takima.race.runner.exceptions.CorrectEmailException;
import com.takima.race.runner.repositories.RegistrationRepository;
import com.takima.race.runner.repositories.RunnerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class RunnerService {

	private final RunnerRepository runnerRepository;

	public RunnerService(RunnerRepository runnerRepository) {
		this.runnerRepository = runnerRepository;
	}

	public List<Runner> getAll() {
		return runnerRepository.findAll();
	}

	public Runner getById(Long id) {
		return runnerRepository.findById(id).orElseThrow(() ->
			new ResponseStatusException(
				HttpStatus.NOT_FOUND,
				String.format("Runner %s not found", id)
			)
		);
	}

	public Runner create(Runner runner) {
		if(runner.getEmail().indexOf('@') == -1){
			throw new CorrectEmailException();
		}
		return runnerRepository.save(runner);	
	}


	public void delete(Long id){
		runnerRepository.deleteById(id);
	}

	public Runner put(Runner runner, Long id){
		Runner existingRunner = runnerRepository.findById(id).orElseThrow(() -> new RuntimeException("404 not found"));
		existingRunner.setAge(runner.getAge());
		existingRunner.setEmail(runner.getEmail());
		existingRunner.setLastName(runner.getLastName());
		existingRunner.setFirstName(runner.getFirstName());
		return runnerRepository.save(existingRunner);

	}

}
