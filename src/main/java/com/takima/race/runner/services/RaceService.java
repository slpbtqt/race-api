import org.springframework.stereotype.Service;

import com.sun.tools.javac.util.List;
import com.takima.race.runner.entities.Race;
import com.takima.race.runner.repositories.RaceRepository;

public package com.takima.race.runner.services;

@Service
class RaceService {

	private final RaceRepository raceRepository; 
	public RaceRepository(RaceRepository raceRepository){
		this.raceRepository = raceRepository;
}
public List<Race> getAll(){
	return RunnerRepository.findAll();
}
