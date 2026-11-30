package edu.altair.crm.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "aptitudes", uniqueConstraints = @UniqueConstraint(name = "uk_aptitud_nombre_tipo", columnNames = {
		"nombre", "tipo" }))

public class Aptitud {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_aptitud")
	private Long id;

	@Column(nullable = false, length = 100)
	private String nombre;

	@Column(length = 255)
	private String descripcion;

	public Aptitud() {
		super();
	}

	public Aptitud(Long id, String nombre, String descripcion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
