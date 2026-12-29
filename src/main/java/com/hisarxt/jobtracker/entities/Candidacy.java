package com.hisarxt.jobtracker.entities;

import java.time.LocalDate;

import com.hisarxt.jobtracker.enums.CandidacyStatus;

public class Candidacy {
	private Long id;
	private Vacancy vacancy;
	private CandidacyStatus status;
	private String observation;
	private LocalDate appliedTo;
	private LocalDate updatedTo;
	
	public Candidacy() {
		
	}

	public Candidacy(Long id, Vacancy vacancy, CandidacyStatus status, String observation, LocalDate appliedTo,
			LocalDate updatedTo) {
		super();
		this.id = id;
		this.vacancy = vacancy;
		this.status = status;
		this.observation = observation;
		this.appliedTo = appliedTo;
		this.updatedTo = updatedTo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Vacancy getVacancy() {
		return vacancy;
	}

	public void setVacancy(Vacancy vacancy) {
		this.vacancy = vacancy;
	}

	public CandidacyStatus getStatus() {
		return status;
	}

	public void setStatus(CandidacyStatus status) {
		this.status = status;
	}

	public String getObservation() {
		return observation;
	}

	public void setObservation(String observation) {
		this.observation = observation;
	}

	public LocalDate getAppliedTo() {
		return appliedTo;
	}

	public void setAppliedTo(LocalDate appliedTo) {
		this.appliedTo = appliedTo;
	}

	public LocalDate getUpdatedTo() {
		return updatedTo;
	}

	public void setUpdatedTo(LocalDate updatedTo) {
		this.updatedTo = updatedTo;
	}
}
