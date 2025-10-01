package com.sahoo.mytestwork.oneone.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahoo.mytestwork.oneone.dto.UserDetailsDto;
import com.sahoo.mytestwork.onetoone.service.UserBookProfileAddessService;
import com.sahoo.mytestwork.util.CommonUtil;


@RestController
@RequestMapping("/userbookprofileaddess")
public class UserBookProfileAddessController {
	
	@Autowired
	private UserBookProfileAddessService userBookProfileAddessService;
	
	
	@GetMapping("/usernamestartendDate")
	public ResponseEntity<?> getUserDetails(@RequestParam(required=false) String username,
			@RequestParam(required = false) LocalDate startedDate, @RequestParam(required = false) LocalDate endedDate){
		
		List<UserDetailsDto> userDetails = userBookProfileAddessService.getUserDetails(username, startedDate, endedDate);
		return userDetails == null || userDetails.isEmpty()
				?ResponseEntity.noContent().build()
				:CommonUtil.createBuildResponse(userDetails, HttpStatus.OK);
		
	}

}
