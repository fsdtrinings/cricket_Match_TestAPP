package com.ds.app.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Audiance {
	@Id
	@SequenceGenerator(
			name = "audiSeq",
			sequenceName = "audiSeq",
			initialValue = 1100,
			allocationSize = 1
			)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audiSeq")
	private int number;
	private String name;
	private char gender;
	private int age;
	
	@ManyToOne
	@JoinColumn(name = "bookingId")
	private Booking booking;
}
