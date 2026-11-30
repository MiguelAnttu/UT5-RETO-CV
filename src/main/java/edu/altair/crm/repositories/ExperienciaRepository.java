package edu.altair.crm.repositories;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.crm.entities.*;

public interface ExperienciaRepository extends JpaRepository<Experiencia, Long> {
	List<Experiencia> findByCv_Id(Long idCv);
}
