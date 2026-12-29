package com.hisarxt.jobtracker.entities;

import java.time.LocalDate;

import com.hisarxt.jobtracker.enums.Modality;
import com.hisarxt.jobtracker.enums.VacancyStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vacancy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String enterprise;
	private String technology;
	
	@Enumerated(EnumType.STRING)
	private Modality modality;
	
	private String location;
	private String link;
	private LocalDate limitDate;
	
	@Enumerated(EnumType.STRING)
	private VacancyStatus status;
	
	public Vacancy() {
		
	}

	public Vacancy(Long id, String title, String enterprise, String technology, Modality modality, String location,
			String link, LocalDate limitDate, VacancyStatus status) {
		super();
		this.id = id;
		this.title = title;
		this.enterprise = enterprise;
		this.technology = technology;
		this.modality = modality;
		this.location = location;
		this.link = link;
		this.limitDate = limitDate;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getEnterprise() {
		return enterprise;
	}

	public void setEnterprise(String enterprise) {
		this.enterprise = enterprise;
	}

	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}

	public Modality getModality() {
		return modality;
	}

	public void setModality(Modality modality) {
		this.modality = modality;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public LocalDate getLimitDate() {
		return limitDate;
	}

	public void setLimitDate(LocalDate limitDate) {
		this.limitDate = limitDate;
	}

	public VacancyStatus getStatus() {
		return status;
	}

	public void setStatus(VacancyStatus status) {
		this.status = status;
	}
}
