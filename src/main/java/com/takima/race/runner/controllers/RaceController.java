package com.takima.race.runner.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.takima.race.runner.RegistrationRequest;
import com.takima.race.runner.entities.Race;
import com.takima.race.runner.entities.Registration;
import com.takima.race.runner.services.RaceService;
import com.takima.race.runner.services.RegistrationService;


@RestController
@RequestMapping("/races")
public class RaceController {

	private final RegistrationService registrationService; 
	private final RaceService raceService;

	public RaceController(RaceService raceService, RegistrationService registrationService) {
		this.registrationService = registrationService;
		this.raceService = raceService;
	}

	@GetMapping
	public List<Race> getAll() {
		return raceService.getAll();
	}
	

	@PostMapping
	public Race create(@RequestBody Race race){
		return raceService.create(race);
	}

	@GetMapping("/{id}")
	public Race getById(@PathVariable Long id){
		return raceService.getById(id);
	}
	
	@GetMapping("/{raceId}/participants/count")
	public int countRunnersPerRace(@PathVariable Long raceId){
		return registrationService.countRunnerPerRace(raceId);
	}

	@PostMapping("/{raceId}/registrations")
	public Registration addRunnerToRace(@PathVariable Long raceId, @RequestBody RegistrationRequest request){
		return registrationService.addRunnerToRace(raceId, request.getRunnerId());	
	}

	@GetMapping("/{raceId}/registrations")
	public List<Registration> listRunnersOfRace(@PathVariable Long raceId){
		return registrationService.listRunnersOfRace(raceId);	
	}
	
}


