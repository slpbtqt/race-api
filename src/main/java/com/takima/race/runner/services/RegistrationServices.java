package com.takima.race.runner.services;

import org.springframework.stereotype.Service;

import com.takima.race.runner.entities.Registration;
import com.takima.race.runner.repositories.RegistrationRepository;

import java.util.List;

@Service
public class RegistrationServices {

	private final RegistrationRepository registrationRepository;

	public RegistrationServices(RegistrationRepository registrationRepository) {
		this.registrationRepository = registrationRepository;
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
}
