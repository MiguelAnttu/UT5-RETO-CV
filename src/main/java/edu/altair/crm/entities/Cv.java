package edu.altair.crm.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name = "cv")
public class Cv {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cv")
	private Long id;

	@Column(length = 500)
	private String descripcion;

	@Column(name = "fecha_creacion", nullable = false)
	private LocalDate fechaCreacion = LocalDate.now();

	@Column(name = "fecha_actualizacion", nullable = false)
	private LocalDate fechaActualizacion = LocalDate.now();

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_alumno", nullable = false, unique = true, foreignKey = @ForeignKey(name = "fk_cv_alumno"))
	private Alumno alumno;

	@OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Experiencia> experiencias = new ArrayList<>();

	@OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Formacion> formaciones = new ArrayList<>();

	@ManyToMany
	@JoinTable(name = "cv_aptitudes", joinColumns = @JoinColumn(name = "id_cv", foreignKey = @ForeignKey(name = "fk_cv_aptitudes_cv")), inverseJoinColumns = @JoinColumn(name = "id_aptitud", foreignKey = @ForeignKey(name = "fk_cv_aptitudes_aptitud")), uniqueConstraints = @UniqueConstraint(name = "uk_cv_aptitud", columnNames = {
			"id_cv", "id_aptitud" }))
	private Set<Aptitud> aptitudes = new HashSet<>();

	public Cv() {
		super();
	}

	public Cv(Long id, String descripcion, LocalDate fechaCreacion, LocalDate fechaActualizacion, Alumno alumno,
			List<Experiencia> experiencias, List<Formacion> formaciones, Set<Aptitud> aptitudes) {
		super();
		this.id = id;
		this.descripcion = descripcion;
		this.fechaCreacion = fechaCreacion;
		this.fechaActualizacion = fechaActualizacion;
		this.alumno = alumno;
		this.experiencias = experiencias;
		this.formaciones = formaciones;
		this.aptitudes = aptitudes;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDate fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public LocalDate getFechaActualizacion() {
		return fechaActualizacion;
	}

	public void setFechaActualizacion(LocalDate fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	public Alumno getAlumno() {
		return alumno;
	}

	public void setAlumno(Alumno alumno) {
		this.alumno = alumno;
	}

	public List<Experiencia> getExperiencias() {
		return experiencias;
	}

	public void setExperiencias(List<Experiencia> experiencias) {
		this.experiencias = experiencias;
	}

	public List<Formacion> getFormaciones() {
		return formaciones;
	}

	public void setFormaciones(List<Formacion> formaciones) {
		this.formaciones = formaciones;
	}

	public Set<Aptitud> getAptitudes() {
		return aptitudes;
	}

	public void setAptitudes(Set<Aptitud> aptitudes) {
		this.aptitudes = aptitudes;
	}

}
