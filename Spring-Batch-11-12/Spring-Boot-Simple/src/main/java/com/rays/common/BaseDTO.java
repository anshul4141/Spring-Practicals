package com.rays.common;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import org.hibernate.annotations.GenericGenerator;

@MappedSuperclass
public class BaseDTO {

	@Id
	@GenericGenerator(name = "raysPk", strategy = "native")
	@GeneratedValue(generator = "raysPk")
	@Column(name = "ID", unique = true, nullable = false)
	protected int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

}
