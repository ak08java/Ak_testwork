package com.sahoo.mytestwork.oneone.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahoo.mytestwork.oneone.dto.UserBookDto;
import com.sahoo.mytestwork.onetoone.service.UserBookService;
import com.sahoo.mytestwork.onetoone.service.UserServiceOneToOne;
import com.sahoo.mytestwork.util.CommonUtil;


@RestController
@RequestMapping("/usersbook")
public class UserBookController {
   
	@Autowired
    private  UserBookService userBookService;

    
	/*
	 * @GetMapping("/filter") public ResponseEntity<List<UserBookDto>> getUsers(
	 * 
	 * @RequestParam(required=false) LocalDate dob,
	 * 
	 * @RequestParam(required=false) LocalDate publisherYear,
	 * 
	 * @RequestParam(required=false) Double price) {
	 * 
	 * List<UserBookDto> users = userBookService.getUsersWithBooks(dob,
	 * publisherYear, price); return ResponseEntity.ok(users); }
	 */
    
	/*
	 * @GetMapping("/dobpublishedyearprice") public
	 * ResponseEntity<List<UserBookDto>> getbyDobPublishedYearPrice(
	 * 
	 * @RequestParam(required=false) LocalDate dob,
	 * 
	 * @RequestParam(required=false)LocalDate publisherYear,
	 * 
	 * @RequestParam(required=false)Double price) {
	 * 
	 * List<UserBookDto> users = userBookService.getUsersWithBooks(dob,
	 * publisherYear, price); return ResponseEntity.ok(users); }
	 */
	/*
	 * @GetMapping("/search") public ResponseEntity<List<UserBookDto>>
	 * searchUsersWithBooks(
	 * 
	 * @RequestParam(required=false) String email,
	 * 
	 * @RequestParam(required=false) String publisherYear) {
	 * 
	 * List<UserBookDto> result =
	 * userBookService.getUsersWithBookByEmailAndPublisherYear(email,
	 * publisherYear); return ResponseEntity.ok(result); }
	 */
	
	
	@GetMapping("/dobpublishedyearprice")
	public List<UserBookDto> getUsersWithBooksDobPublishYearPrice(@RequestParam(required = false)String dob, 
			@RequestParam(required = false) String publisheredYear, @RequestParam(required = false) Double price){
		List<UserBookDto> dobPublishYearPrice = userBookService.getUsersWithBooksDobPublishYearPrice(dob, publisheredYear, price);
		return dobPublishYearPrice;
	}
	
	
	
	@GetMapping("/usernamestartendDate")
	public ResponseEntity<?>  getbyUserNameStattEndDate(@RequestParam(required = false) String username, 
			@RequestParam(required=false) String startDate, @RequestParam(required=false) String endDate){
		  List<UserBookDto> userNameStattEndDate = userBookService.getbyUserNameStattEndDate(username, startDate, endDate);
		  return userNameStattEndDate == null || userNameStattEndDate.isEmpty()
		            ? ResponseEntity.noContent().build()
		            : CommonUtil.createBuildResponse(userNameStattEndDate, HttpStatus.OK);
	}
	
	
	@GetMapping("/titlestartenddate")
	public ResponseEntity<?> gstByTitleStartendDate( @RequestParam(required=false)String title, @RequestParam(required=false) String startDate,
			@RequestParam(required =false)String enddate){
		List<UserBookDto> TitleStartendDate = userBookService.gstByTitleStartendDate(title, startDate, enddate);
		
		return TitleStartendDate == null || TitleStartendDate.isEmpty()
				?ResponseEntity.noContent().build()
						:CommonUtil.createBuildResponse(TitleStartendDate, HttpStatus.OK);
				
			}

	@GetMapping("/authorstartdateendDate")
	public ResponseEntity<?> getByAuthorStartEndDate(@RequestParam(required = false) String author,
			@RequestParam(required=false)String startDate, @RequestParam(required = false) String enddate){
		
		List<UserBookDto> startEndDate = userBookService.getByauthorStartEndDate(author, startDate, enddate);
		
		return startEndDate == null || startEndDate.isEmpty()
				?ResponseEntity.noContent().build()
						:CommonUtil.createBuildResponse(startEndDate, HttpStatus.OK);
					
	}
	
	@GetMapping("/priceminmaxstaratdatenddate")
	public ResponseEntity<?> getBypriceDateRang(@RequestParam(required=false) Double minPrice,
			@RequestParam(required=false)Double maxPrice, @RequestParam(required=false)String startDate, @RequestParam(required=false)String endDate){
		List<UserBookDto> bypriceDateRange = userBookService.getBypriceDateRange(minPrice, maxPrice, startDate, endDate);
		
		return bypriceDateRange == null || bypriceDateRange.isEmpty()
				?ResponseEntity.noContent().build()
						:CommonUtil.createBuildResponse(bypriceDateRange, HttpStatus.OK);
		
	}

	
	  @GetMapping("/startEndDatePublishedyearrange")
	    public ResponseEntity<?>  getByFilter(
	            @RequestParam(required = false) String publishedstartYear,
	            @RequestParam(required = false) String publishedendYear,
	            @RequestParam(required = false) String startDate,
	            @RequestParam(required = false) String endDate
	    ) {
	         List<UserBookDto> yearrangDate = userBookService.getByauthorStartEndDate(publishedstartYear, publishedendYear, startDate, endDate);
	         return yearrangDate == null || yearrangDate.isEmpty()
	 				?ResponseEntity.noContent().build()
	 						:CommonUtil.createBuildResponse(yearrangDate, HttpStatus.OK);
	  }
	  
	  
	  @GetMapping("/titlePublishedyearrange")
	  public ResponseEntity<?>   getBytitlepublishedYeaerRange(@RequestParam(required = false) String title,
			  @RequestParam(required = false) String publishedstartYear,     @RequestParam(required = false) String publishedendYear){
			List<UserBookDto> yeaerRange = userBookService.getBytitlepublishedYeaerRange(title, publishedstartYear, publishedendYear);
		      return yeaerRange == null || yeaerRange.isEmpty()
		    		  ?ResponseEntity.noContent().build()
		    		 :CommonUtil.createBuildResponse(yeaerRange, HttpStatus.OK);
		  
		 
		  
	  }
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
}
