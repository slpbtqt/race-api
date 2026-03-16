package com.takima.race.runner.entities;

import java.sql.Date;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Registration {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private long id;
	private long runnerId;
	private long raceId;
	private Date date;

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		Registration registration  = (Registration) o;
		return Objects.equals(id, registration.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(runnerId);
	}
	//Getter and setter
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}

	public long getRunnerId() {
		return runnerId;
	}
	public void setRunnerId(long runnerId) {
		this.runnerId = runnerId;
	}

	public long getRaceId() {
		return raceId;
	}
	public void setRaceId(long raceId) {
		this.raceId = raceId;
	}

	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}


}
