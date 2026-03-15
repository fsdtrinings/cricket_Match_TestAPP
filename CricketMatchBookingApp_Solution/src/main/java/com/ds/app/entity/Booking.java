package com.ds.app.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Booking {

	@Id
	@SequenceGenerator(
			name = "bookingSeq",
			sequenceName = "bookingSeq",
			initialValue = 200,
			allocationSize = 1
			)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bookingSeq")
	private int bookingid;
	
	@ManyToOne
	@JoinColumn(name = "matchNumber")
	private CricketMatch match;
	
	@OneToMany(mappedBy = "booking",cascade = CascadeType.PERSIST)
	List<Audiance> allAudiance;
}
