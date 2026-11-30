package edu.altair.crm.repositories;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.crm.entities.*;

public interface CvRepository extends JpaRepository<Cv, Long> {
	Optional<Cv> findByAlumno_Id(Long idAlumno);

	boolean existsByAlumno_Id(Long idAlumno);

	boolean existsByAptitudes_Id(Long idAptitud);
}
