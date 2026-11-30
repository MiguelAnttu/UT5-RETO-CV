package edu.altair.crm.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "experiencias")
public class Experiencia {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_experiencia")
	private Long id;

	@Column(nullable = false, length = 150)
	private String empresa;

	@Column(nullable = false, length = 100)
	private String puesto;

	@Column(length = 500)
	private String descripcion;

	@Column(name = "fecha_inicio", nullable = false)
	private LocalDate fechaInicio;

	@Column(name = "fecha_fin")
	private LocalDate fechaFin;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_cv", nullable = false, foreignKey = @ForeignKey(name = "fk_experiencia_cv"))
	private Cv cv;

	public Experiencia() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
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

	public Experiencia(Long id, String empresa, String puesto, String descripcion, LocalDate fechaInicio,
			LocalDate fechaFin, Cv cv) {
		super();
		this.id = id;
		this.empresa = empresa;
		this.puesto = puesto;
		this.descripcion = descripcion;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.cv = cv;
	}

}
