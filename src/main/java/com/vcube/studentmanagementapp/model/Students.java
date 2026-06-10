package com.vcube.studentmanagementapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Students {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Student name cannot be empty")
	@Column(nullable = false)
	private String name;

	@Email(message = "Enter valid email")
	@NotBlank(message = "Email cannot be empty")
	@Column(nullable = false, unique = true)
	private String email;

	@NotBlank(message = "Course cannot be empty")
	@Column(nullable = false)
	private String course;

	@NotBlank(message = "Phone number cannot be empty")
	@Column(nullable = false, length = 10)
	private String phone;
}
