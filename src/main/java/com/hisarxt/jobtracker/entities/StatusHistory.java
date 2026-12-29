package com.hisarxt.jobtracker.entities;

import java.time.LocalDate;

import com.hisarxt.jobtracker.enums.CandidacyStatus;

public class StatusHistory {
	private Long id;
	private Candidacy candidacy;
	private CandidacyStatus latestStatus;
	private CandidacyStatus newStatus;
	private LocalDate updatedTo;
	
	public StatusHistory() {
		
	}

	public StatusHistory(Long id, Candidacy candidacy, CandidacyStatus latestStatus, CandidacyStatus newStatus,
			LocalDate updatedTo) {
		super();
		this.id = id;
		this.candidacy = candidacy;
		this.latestStatus = latestStatus;
		this.newStatus = newStatus;
		this.updatedTo = updatedTo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Candidacy getCandidacy() {
		return candidacy;
	}

	public void setCandidacy(Candidacy candidacy) {
		this.candidacy = candidacy;
	}

	public CandidacyStatus getLatestStatus() {
		return latestStatus;
	}

	public void setLatestStatus(CandidacyStatus latestStatus) {
		this.latestStatus = latestStatus;
	}

	public CandidacyStatus getNewStatus() {
		return newStatus;
	}

	public void setNewStatus(CandidacyStatus newStatus) {
		this.newStatus = newStatus;
	}

	public LocalDate getUpdatedTo() {
		return updatedTo;
	}

	public void setUpdatedTo(LocalDate updatedTo) {
		this.updatedTo = updatedTo;
	}
}
