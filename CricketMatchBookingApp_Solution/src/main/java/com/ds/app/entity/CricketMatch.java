package com.ds.app.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CricketMatch {

	@Id
	@SequenceGenerator(
			name = "matchSeq",
			sequenceName = "matchSeq",
			initialValue = 5000,
			allocationSize = 1
			)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "matchSeq")
	private int matchNumber;
	private String dateOfMatch;
	private String cityName;
	final int seats = 20;
	
	@OneToMany(mappedBy = "match", cascade = CascadeType.PERSIST)
	List<Booking> allBookings;
}
