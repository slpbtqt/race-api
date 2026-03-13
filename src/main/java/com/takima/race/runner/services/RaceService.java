package com.takima.race.runner.services;

import java.io.ObjectOutputStream.PutField;
import java.util.List;
import org.springframework.stereotype.Service;
import com.takima.race.runner.entities.Race;
import com.takima.race.runner.repositories.RaceRepository;

@Service
public class RaceService {

	private final RaceRepository raceRepository;

	public RaceService(RaceRepository raceRepository) {
		this.raceRepository = raceRepository;
	}

	public List<Race> getAll() {
		return raceRepository.findAll();
	}


	public Race create(Race race){
		return raceRepository.save(race);	
}
}

