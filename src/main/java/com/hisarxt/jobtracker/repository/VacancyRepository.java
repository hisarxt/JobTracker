package com.hisarxt.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hisarxt.jobtracker.entities.Vacancy;

public interface VacancyRepository extends JpaRepository<Vacancy, Long>{

}
