package com.ds.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ds.app.entity.*;
import com.ds.app.repository.IAudianceRepository;
import com.ds.app.repository.IBookingRepository;
import com.ds.app.repository.ICricketMatchRepository;

@Configuration
public class AppSeeder {
	@Autowired
	ICricketMatchRepository matchRepo;
	@Autowired
	IBookingRepository bookingRepo;
	@Autowired
	IAudianceRepository audiRepo;

	@Bean
	public CommandLineRunner insertData() {

		return new CommandLineRunner() {

			@Override
			public void run(String... args) throws Exception {

				CricketMatch m1 = new CricketMatch();
				m1.setDateOfMatch("23-03-2026");
				m1.setCityName("Delhi");

				CricketMatch m2 = new CricketMatch();
				m2.setDateOfMatch("27-03-2026");
				m2.setCityName("Mumbai");

				CricketMatch m3 = new CricketMatch();
				m3.setDateOfMatch("28-03-2026");
				m3.setCityName("Pune");

				matchRepo.save(m1);
				matchRepo.save(m2);
				matchRepo.save(m3);

				Booking b1 = new Booking();
				b1.setMatch(m1);

				Booking b2 = new Booking();
				b2.setMatch(m1);

				Booking b3 = new Booking();
				b3.setMatch(m1);

				Booking b4 = new Booking();
				b4.setMatch(m1);

				Booking b5 = new Booking();
				b5.setMatch(m2);

				Booking b6 = new Booking();
				b6.setMatch(m2);

				Booking b7 = new Booking();
				b7.setMatch(m3);

				Booking b8 = new Booking();
				b8.setMatch(m3);

				bookingRepo.save(b1);
				bookingRepo.save(b2);
				bookingRepo.save(b3);
				bookingRepo.save(b4);
				bookingRepo.save(b5);
				bookingRepo.save(b6);
				bookingRepo.save(b7);
				bookingRepo.save(b8);

				Audiance a1 = new Audiance();
				a1.setName("Ramesh");
				a1.setGender('M');
				a1.setAge(30);
				a1.setBooking(b1);

				Audiance a2 = new Audiance();
				a2.setName("Lokesh");
				a2.setGender('M');
				a2.setAge(30);
				a2.setBooking(b1);

				Audiance a3 = new Audiance();
				a3.setName("Ganesh");
				a3.setGender('M');
				a3.setAge(30);
				a3.setBooking(b1);

				Audiance a4 = new Audiance();
				a4.setName("Suresh");
				a4.setGender('M');
				a4.setAge(30);
				a4.setBooking(b2);

				Audiance a5 = new Audiance();
				a5.setName("Mahesh");
				a5.setGender('M');
				a5.setAge(30);
				a5.setBooking(b2);

				Audiance a6 = new Audiance();
				a6.setName("Rakesh");
				a6.setGender('M');
				a6.setAge(30);
				a6.setBooking(b2);

				Audiance a7 = new Audiance();
				a7.setName("Bhavesh");
				a7.setGender('M');
				a7.setAge(30);
				a7.setBooking(b2);
				
				Audiance a8 = new Audiance();
				a8.setName("Kavita");
				a8.setGender('F');
				a8.setAge(30);
				a8.setBooking(b3);
				
				Audiance a9 = new Audiance();
				a9.setName("Sarita");
				a9.setGender('F');
				a9.setAge(30);
				a9.setBooking(b3);
				
				
				
				

				audiRepo.save(a1);
				audiRepo.save(a2);
				audiRepo.save(a3);
				audiRepo.save(a4);
				audiRepo.save(a5);
				audiRepo.save(a6);
				audiRepo.save(a7);
				audiRepo.save(a8);
				audiRepo.save(a9);
				

				System.out.println("All Sample Data Inserted");
			}
		};
	}
}
