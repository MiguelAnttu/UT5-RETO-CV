package edu.altair.crm.repositories;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.crm.entities.*;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
	Optional<Alumno> findByDni(String dni);
}
