package com.example.demo.data.model;

import jakarta.persistence.*;

@Entity
@Table(name = "person")
public class Person {
	@Id
	@GeneratedValue
	private Integer id;

	@Column(length = 30, nullable = false)
	private String name;

	@Column(length = 30, nullable = false)
	private String lastName;

	private Integer years;

	private String address;
}
