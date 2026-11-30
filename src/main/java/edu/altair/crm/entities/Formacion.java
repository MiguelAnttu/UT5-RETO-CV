package edu.altair.crm.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "formaciones")

public class Formacion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_formacion")
	private Long id;

	@Column(nullable = false, length = 150)
	private String centro;

	@Column(nullable = false, length = 150)
	private String titulacion;

	@Column(name = "fecha_inicio", nullable = false)
	private LocalDate fechaInicio;

	@Column(name = "fecha_fin")
	private LocalDate fechaFin;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cv", nullable = false, foreignKey = @ForeignKey(name = "fk_formacion_cv"))
	private Cv cv;

	public Formacion() {
		super();
	}

	public Formacion(Long id, String centro, String titulacion, LocalDate fechaInicio, LocalDate fechaFin, Cv cv) {
		super();
		this.id = id;
		this.centro = centro;
		this.titulacion = titulacion;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.cv = cv;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCentro() {
		return centro;
	}

	public void setCentro(String centro) {
		this.centro = centro;
	}

	public String getTitulacion() {
		return titulacion;
	}

	public void setTitulacion(String titulacion) {
		this.titulacion = titulacion;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Cv getCv() {
		return cv;
	}

	public void setCv(Cv cv) {
		this.cv = cv;
	}

}
