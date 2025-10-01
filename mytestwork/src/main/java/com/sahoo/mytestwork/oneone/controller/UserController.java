package com.sahoo.mytestwork.oneone.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahoo.mytestwork.exception.ResourceNotFoundException;
import com.sahoo.mytestwork.oneone.dto.UserBookDto;
import com.sahoo.mytestwork.oneone.dto.UserDto;
import com.sahoo.mytestwork.onetoone.service.UserServiceOneToOne;
import com.sahoo.mytestwork.util.CommonUtil;


@RestController
@RequestMapping("/users/onetoone")
public class UserController {

    @Autowired
    private UserServiceOneToOne userService;

    @PostMapping("/saveuser")
    public ResponseEntity<?> createUser(@RequestBody UserDto userDTO) {
        UserDto createdUser = userService.createUser(userDTO);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
    
    @PutMapping("/updateuser/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserDto userDTO) throws ResourceNotFoundException {
        UserDto updatedUser = userService.updateUser(id, userDTO);
        return ResponseEntity.ok(updatedUser);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) throws ResourceNotFoundException {
        UserDto userDTO = userService.getUserById(id);
        return ResponseEntity.ok(userDTO);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) throws ResourceNotFoundException {
    	userService.deleteUser(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
	
    @PostMapping("usersaveupdate")
    public ResponseEntity<UserDto> createOrUpdateUser(
            @RequestParam(required = false) Long userId,
            @RequestBody UserDto userDTO) {
        try {
            UserDto savedUser = userService.saveOrUpdateUser(userId, userDTO);
            return ResponseEntity.ok(savedUser);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
	
    
    @GetMapping("/username/UserNameDescendingorder")
    public ResponseEntity<?> showUserNameescendingOrdrer(){
    	List<UserDto> UserNameDescendingorder = userService.showUserNameDescendingorder();
    	
    	
    	if(CollectionUtils.isEmpty(UserNameDescendingorder)) {
    		 return ResponseEntity.noContent().build();
		 }
		 else {
			 return CommonUtil.createBuildResponse(UserNameDescendingorder, HttpStatus.OK);
		 }

    	
    }
    
    
    //pass any filed from userDto it show filed on descending order
   @GetMapping("/dynamicallydescendingorder")
    public ResponseEntity<?> getAllUsersSortedDyanmacally(@RequestParam String fileld){
    	
    	List<UserDto> allUsersSorted = userService.getAllUsersSortedDyanmacally(fileld);
    	if(CollectionUtils.isEmpty(allUsersSorted)) {
    		 return ResponseEntity.noContent().build();
    	}
    	else {
    		return CommonUtil.createBuildResponse(allUsersSorted, HttpStatus.OK);
    	}
    	
    }
    
    
   @GetMapping("/dynamicallydescendingorderactiveuser")
   public ResponseEntity<?> getAllUsersSortedDyanmacallyActiveDESC(
           @RequestParam(defaultValue = "username") String field) {

       List<UserDto> allUsersSorted = userService.getActiveUsersSortedDesc(field);
       if (CollectionUtils.isEmpty(allUsersSorted)) {
           return ResponseEntity.noContent().build();
       }
       return CommonUtil.createBuildResponse(allUsersSorted, HttpStatus.OK);
   }
   
   @GetMapping("/dynamicallyascendingorderactiveuser")
   public ResponseEntity<?> getAllUsersSortedDyanmacallyActiveSAC(
           @RequestParam(defaultValue = "username") String field) {

       List<UserDto> allUsersSorted = userService.getActiveUsersSortedASC(field);
       if (CollectionUtils.isEmpty(allUsersSorted)) {
           return ResponseEntity.noContent().build();
       }
       return CommonUtil.createBuildResponse(allUsersSorted, HttpStatus.OK);
   }
   

	@GetMapping("/titlestartenddate")
	public ResponseEntity<?> gstByTitleStartendDate( @RequestParam(required=false)String title, @RequestParam(required=false) String startDate,
			@RequestParam(required =false)String enddate){
		List<UserBookDto> TitleStartendDate = userService.gstByTitleStartendDate(title, startDate, enddate);

		return TitleStartendDate == null || TitleStartendDate.isEmpty()
				?ResponseEntity.noContent().build()
						:CommonUtil.createBuildResponse(TitleStartendDate, HttpStatus.OK);
				
			}@GetMapping("/authorstartdateendDate")
			public ResponseEntity<?> getByAuthorStartEndDate(@RequestParam(required = false) String author,
					@RequestParam(required=false)String startDate, @RequestParam(required = false) String enddate){
				
				List<UserBookDto> startEndDate = userService.getByauthorStartEndDate(author, startDate, enddate);
				
				return startEndDate == null || startEndDate.isEmpty()
						?ResponseEntity.noContent().build()
								:CommonUtil.createBuildResponse(startEndDate, HttpStatus.OK);
						
				
			}
			
			
	

}
