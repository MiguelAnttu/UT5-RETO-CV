package edu.altair.crm.repositories;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.altair.crm.entities.*;

public interface FormacionRepository extends JpaRepository<Formacion, Long> {
	List<Formacion> findByCv_Id(Long idCv);
}
