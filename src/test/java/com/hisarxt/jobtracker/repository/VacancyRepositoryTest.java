package com.hisarxt.jobtracker.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.hisarxt.jobtracker.entities.Vacancy;
import com.hisarxt.jobtracker.enums.Modality;
import com.hisarxt.jobtracker.enums.VacancyStatus;

@DataJpaTest
class VacancyRepositoryTests {
	
	@Autowired
	private VacancyRepository vacancyRepository;

	@Test
	void shouldSaveAndFindVacancy() {
		Vacancy vacancy = new Vacancy(
				null,
				"Estágio Backend Java",
				"Empresa Frios",
				"Java e Spring Boot",
				Modality.REMOTE,
				"Brasil",
				"https://empresafrios.com/vaga",
				LocalDate.of(2027, 1, 30),
				VacancyStatus.OPEN
		);
		
		Vacancy savedVacancy = vacancyRepository.save(vacancy);
		
		assertNotNull(savedVacancy.getId());
		
		Optional<Vacancy> foundVacancy =
				vacancyRepository.findById(savedVacancy.getId());
		
		assertTrue(foundVacancy.isPresent());
		assertEquals("Estágio Backend Java", foundVacancy.get().getTitle());
		assertEquals("Empresa Frios", foundVacancy.get().getEnterprise());
	}

}
