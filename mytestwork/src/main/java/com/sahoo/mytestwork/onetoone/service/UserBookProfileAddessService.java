package com.sahoo.mytestwork.onetoone.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sahoo.mytestwork.oneone.dto.UserDetailsDto;
import com.sahoo.mytestwork.onetoone.repository.UsersRepository;

@Service
public class UserBookProfileAddessService {
	
	
	@Autowired
	private UsersRepository userRepository;
	
	 public List<UserDetailsDto> getUserDetails(String username, LocalDate startedDate, LocalDate endedDate) {
	        List<Object[]> results = userRepository.fetchUserWithDetailss(username, startedDate, endedDate);

	        // map Object[] -> UserDetailsDto
	        return results.stream().map(obj -> new UserDetailsDto(
	                (Long) obj[0],                 // userId
	                (String) obj[1],              // username
	                (String) obj[2],              // email
	                (LocalDate) obj[3],           // bookStartDate
	                (LocalDate) obj[4],           // bookEndDate
	                (Long) obj[5],                // bookId
	                (Double) obj[6],              // bookPrice
	                (LocalDate) obj[7],           // publishedYear
	                (Long) obj[8],                // profileId
	                (String) obj[9],              // city
	                (Long) obj[10],               // addressId
	                (String) obj[11],             // postalCode
	                (LocalDate) obj[12],          // addressStartedDate
	                (LocalDate) obj[13],          // addressEndedDate
	                (Double) obj[14]              // addressPrice
	        )).toList();
	    }
	}


