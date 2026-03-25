package com.takima.race.runner.services;

import org.springframework.stereotype.Service;

import com.takima.race.runner.RegistrationRequest;
import com.takima.race.runner.entities.Race;
import com.takima.race.runner.entities.Registration;
import com.takima.race.runner.exceptions.AlreadyRegisteredException;
import com.takima.race.runner.exceptions.MaxRunnerException;
import com.takima.race.runner.repositories.RaceRepository;
import com.takima.race.runner.repositories.RegistrationRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationService {

	private final RegistrationRepository registrationRepository;
	private final RaceRepository raceRepository;

	public RegistrationService(RegistrationRepository registrationRepository, RaceRepository raceRepository) {
		this.registrationRepository = registrationRepository;
		this.raceRepository = raceRepository;
	}

	public int countRunnerPerRace(Long raceId) {
		List<Registration> registrations = registrationRepository.findAll();

		for (int i = 0; i < registrations.size(); i++) {
			if (registrations.get(i).getRaceId() != raceId) {
				registrations.remove(i);
				i--;
			}
		}

		return registrations.size();
	}
	public Registration addRunnerToRace(Long raceId, Long runnerId){
			
	List<Registration> registrations = registrationRepository.findAll();
	for (int i = 0; i < registrations.size(); i++) {
		Race race = raceRepository.findById(raceId)
		.orElseThrow(() -> new RuntimeException("Race not found"));

		int current = countRunnerPerRace(raceId);

		if (current >= race.getMaxParticipants()) {
			throw new MaxRunnerException();
}
		}
	} 
	  
		Registration registration = new Registration();
		registration.setRunnerId(runnerId);
		registration.setRaceId(raceId);
		registration.setRegistrationDate(LocalDate.now());
		 
		return registrationRepository.save(registration);
	}

	public List<Registration> listRunnersOfRace(Long raceId){
		List<Registration> registrations = registrationRepository.findAll();

		for (int i = 0; i < registrations.size(); i++) {
			if (registrations.get(i).getRaceId() != raceId) {
				registrations.remove(i);
				i--;
			}
		}
	return registrations;
	}

	public List<Long> listRacesOfRunner(Long runnerId){

		List<Registration> registrations = registrationRepository.findAll();
		List<Long> rList = new ArrayList<>();

		for (Registration r : registrations) {
			if (r.getRunnerId() == runnerId) {
				rList.add(r.getRaceId());
			}
		}

		return rList;
	}
		
}
