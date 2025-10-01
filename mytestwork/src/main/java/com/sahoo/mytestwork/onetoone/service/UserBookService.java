package com.sahoo.mytestwork.onetoone.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sahoo.mytestwork.oneone.dto.SerchemailpriceDto;
import com.sahoo.mytestwork.oneone.dto.UserBookDto;
import com.sahoo.mytestwork.onetoone.repository.UsersRepository;



@Service
public class UserBookService {
	
	@Autowired
	private UsersRepository userRepository;

	@Autowired
	private ModelMapper modelMapper;

	

	public List<UserBookDto> getUsersWithBooksDobPublishYearPrice(String dobStr, String publishedYearStr, Double price) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		  LocalDate dob = null;
		    LocalDate publishedYear = null;

		    if (Objects.nonNull(dobStr) && !dobStr.isBlank()) {
		        dob = LocalDate.parse(dobStr, formatter);
		    }

		    if (Objects.nonNull(publishedYearStr) && !publishedYearStr.isBlank()) {
		        publishedYear = LocalDate.parse(publishedYearStr, formatter);
		    }
		List<Object[]> results = userRepository.findUsersWithBookByDobAndPublisherYearAndPrice(dob, publishedYear,
				price);

		return results.stream().map(row -> new UserBookDto((Long) row[0], // userId
				(String) row[1], // username
				(String) row[2], // email
				(LocalDate) row[3], // dob
				(Long) row[4], // bookId
				(LocalDate) row[5], // publishedYear
				(LocalDate) row[6], // startDate
				(LocalDate) row[7], // endDate
				(Double) row[8] // price
		)).toList();
	}
	
public List<UserBookDto> getbyUserNameStattEndDate(String username, String startedDate, String endedDate){
	DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	LocalDate startDate = null;
	LocalDate endDate = null;
	
	if(Objects.nonNull(startedDate) &&  !startedDate.isBlank()){
		startDate=LocalDate.parse(startedDate, formatter);
	}
	
	if(Objects.nonNull(endedDate) && !endedDate.isBlank()) {
		endDate = LocalDate.parse(endedDate,formatter);
	}
		
		List<Object[]> results = userRepository.findByUserWithBookuserNametartendDate(username, startDate, endDate);
	

	return results.stream().map(row -> new UserBookDto((Long) row[0], // userId
			(String) row[1], // username
			(String) row[2], // email
			(LocalDate) row[3], // dob
			(Long) row[4], // bookId
			(LocalDate) row[5], // publishedYear
			(LocalDate) row[6], // startDate
			(LocalDate) row[7], // endDate
			(Double) row[8] // price
	)).toList();
}
	
	public List<UserBookDto> gstByTitleStartendDate(String title, String startDatestr, String endDatestr){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate startDate = null;
		LocalDate endDate = null;
		if(Objects.nonNull(startDatestr)  && !startDatestr.isBlank() ) {
			startDate=LocalDate.parse(startDatestr, formatter);
		}
			
		if(Objects.nonNull(endDatestr)  &&  !endDatestr.isBlank()) {
			endDate=LocalDate.parse(endDatestr, formatter);
		}
		
		
		List<Object[]> byTitlestartendDate = userRepository.findByTitlestartendDate(title, startDate, endDate);
	
		return byTitlestartendDate.stream().map(row -> new UserBookDto((Long) row[0], //userId
				(String) row[1], // username
				(String) row[2], // emai
				(LocalDate) row[3], // dob
				(Long) row[4], // bookId
				(LocalDate) row[5], // publishedYear
				(LocalDate) row[6], // startDate
				(LocalDate) row[7], // endDate
				(Double) row[8] // price
				)).toList();
		
	
}

	public List<UserBookDto> getByauthorStartEndDate(String authour, String stratDatestr, String enddatestr){
	
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate startDate = null;
		LocalDate endDate = null;
		
		if( Objects.nonNull(stratDatestr) && !stratDatestr.isBlank()) {
			startDate =LocalDate.parse(stratDatestr, formatter);
		}
		if(Objects.nonNull(enddatestr) && !enddatestr.isBlank()) {
			endDate = LocalDate.parse(enddatestr, formatter);
		}
		 List<Object[]> authorstartendDate = userRepository.findByauthorStartendDate(authour, startDate, endDate);
		 return authorstartendDate.stream().map(row -> new UserBookDto((Long) row[0], //userId
					(String) row[1], // username
					(String) row[2], // emai
					(LocalDate) row[3], // dob
					(Long) row[4], // bookId
					(LocalDate) row[5], // publishedYear
					(LocalDate) row[6], // startDate
					(LocalDate) row[7], // endDate
					(Double) row[8] // price
					)).toList();
			
	}

	public List<UserBookDto> getBypriceDateRange(Double minPrice, Double maxPrice, String stratDatestr, String endDatestr){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		LocalDate startDate = null;
		LocalDate endDate =null;
		if( Objects.nonNull(stratDatestr) && !stratDatestr.isBlank()) {
			startDate=LocalDate.parse(stratDatestr, formatter);
		}
		
		if(Objects.nonNull(endDatestr) && !endDatestr.isBlank()) {
			endDate = LocalDate.parse(endDatestr, formatter);
		}
		List<Object[]> priceAndDateRange = userRepository.findByPriceAndDateRange(minPrice, maxPrice, startDate, endDate);
		return priceAndDateRange.stream().map(row -> new UserBookDto((Long) row[0],//userId
				(String) row[1], //username
				(String) row[2], //email
				(LocalDate) row[3], //dob
				(Long) row[4], //bookId
				(LocalDate) row[5],  //publishedYear
				(LocalDate) row[6], //startDate
				(LocalDate) row[7],  //endDate
				(Double)  row[8]     //price
				)).toList();
	}
	
	public List<UserBookDto> getByauthorStartEndDate(String publishedstartYearstr, String publishedendYearstr, String startDatestr,
			String endDatestr) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		LocalDate publishedstartYear = null;
		LocalDate publishedendYear = null;
		LocalDate startDate = null;
		LocalDate endDate = null;
		
		if(Objects.nonNull(publishedstartYearstr) && !publishedstartYearstr.isBlank()) {
			publishedstartYear=LocalDate.parse(publishedendYearstr, formatter);
		}
		if(Objects.nonNull(publishedendYearstr)  && !publishedendYearstr.isBlank()) {
			publishedendYear=LocalDate.parse(publishedendYearstr, formatter);
		}
		
		if(Objects.nonNull(startDatestr)  && !startDatestr.isBlank()) {
			startDate=LocalDate.parse(startDatestr, formatter);
		}
		if(Objects.nonNull(endDatestr) && !endDatestr.isBlank()) {
			endDate=LocalDate.parse(endDatestr,formatter);
		}
		
		List<Object[]> bystartenddatepublishedYearrang = userRepository.FindBystartenddatepublishedYearrang(publishedstartYear, publishedendYear, startDate, endDate);
		
		return bystartenddatepublishedYearrang.stream().map(row -> new UserBookDto(
				(Long) row[0], //userId
				(String) row[1], // username
				(String) row[2], // emai
				(LocalDate) row[3], // dob
				(Long) row[4], // bookId
				(LocalDate) row[5], // publishedYear
				(LocalDate) row[6], // startDate
				(LocalDate) row[7], // endDate
				(Double) row[8] // price
				)).toList();		
		
	}
	
	public List<UserBookDto> getBytitlepublishedYeaerRange(String title, String publishedstartYearstr, String publishedyearendstr){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		LocalDate publishedstartYear = null;
		LocalDate publishedendYear =null;
		
		if(Objects.nonNull(publishedstartYearstr) && !publishedstartYearstr.isBlank()) {
			publishedstartYear=LocalDate.parse(publishedstartYearstr, formatter);
		}
		if(Objects.nonNull(publishedyearendstr) && !publishedyearendstr.isBlank()) {
			publishedendYear=LocalDate.parse(publishedyearendstr, formatter);
		}
		 List<Object[]> titlesPublishedYearRange = userRepository.findByTitlesPublishedYearRange(title, publishedstartYear, publishedendYear);
		return titlesPublishedYearRange.stream().map(row -> new UserBookDto(
				(Long) row[0], //userId
				(String) row[1], // username
				(String) row[2], // emai
				(LocalDate) row[3], // dob
				(Long) row[4], // bookId
				(LocalDate) row[5], // publishedYear
				(LocalDate) row[6], // startDate
				(LocalDate) row[7], // endDate
				(Double) row[8] // price
				)).toList();
	}
	
	
	
		
		
	
	
}

