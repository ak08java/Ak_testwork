package com.sahoo.mytestwork.onetoone.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.data.domain.Sort;

import com.sahoo.mytestwork.exception.ResourceNotFoundException;
import com.sahoo.mytestwork.oneone.dto.AddressDto;
import com.sahoo.mytestwork.oneone.dto.ProfileDto;
import com.sahoo.mytestwork.oneone.dto.UserBookDto;
import com.sahoo.mytestwork.oneone.dto.UserDto;
import com.sahoo.mytestwork.onetoone.entity.Address;
import com.sahoo.mytestwork.onetoone.entity.Profile;
import com.sahoo.mytestwork.onetoone.entity.User;
import com.sahoo.mytestwork.onetoone.repository.UsersRepository;
import com.sahoo.mytestwork.util.constant.UserConstants;

@Service
public class UserServiceOneToOne {

	@Autowired
	private UsersRepository usersRepository;

	@Autowired
	private ModelMapper modelMapper;

	
	
	//save user
	public UserDto createUser(UserDto userDTO) {
		// Convert DTO → Entity
		User user = modelMapper.map(userDTO, User.class);

		// Save parent (cascades to children)
		User savedUser = usersRepository.save(user);

		// Convert back to DTO
		return modelMapper.map(savedUser, UserDto.class);
	}

	
	//update user
	public UserDto updateUser(Long userId, UserDto userDTO) throws ResourceNotFoundException {

		User existingUser = usersRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

		// Update User fields (only non-null)
		if (userDTO.getUsername() != null)
			existingUser.setUsername(userDTO.getUsername());
		if (userDTO.getEmail() != null)
			existingUser.setEmail(userDTO.getEmail());
		if (userDTO.getPhone() != null)
			existingUser.setPhone(userDTO.getPhone());
		if (userDTO.getGender() != null)
			existingUser.setGender(userDTO.getGender());
		if (userDTO.getDob() != null)
			existingUser.setDob(userDTO.getDob());
		if (userDTO.getStatus() != null)
			existingUser.setStatus(userDTO.getStatus());
		if (userDTO.getRole() != null)
			existingUser.setRole(userDTO.getRole());
		if (userDTO.getNationality() != null)
			existingUser.setNationality(userDTO.getNationality());

		// Update Profile if provided

		if (userDTO.getProfile() != null) {
			Profile profile = existingUser.getProfile();
			if (profile == null) {
				profile = new Profile();
				existingUser.setProfile(profile);
			}
			ProfileDto profileDTO = userDTO.getProfile();
			if (profileDTO.getFirstName() != null)
				profile.setFirstName(profileDTO.getFirstName());
			if (profileDTO.getLastName() != null)
				profile.setLastName(profileDTO.getLastName());
			if (profileDTO.getBio() != null)
				profile.setBio(profileDTO.getBio());
			if (profileDTO.getOccupation() != null)
				profile.setOccupation(profileDTO.getOccupation());
			if (profileDTO.getCompany() != null)
				profile.setCompany(profileDTO.getCompany());
			if (profileDTO.getWebsite() != null)
				profile.setWebsite(profileDTO.getWebsite());
			if (profileDTO.getLinkedin() != null)
				profile.setLinkedin(profileDTO.getLinkedin());
			if (profileDTO.getTwitter() != null)
				profile.setTwitter(profileDTO.getTwitter());
			if (profileDTO.getSkills() != null)
				profile.setSkills(profileDTO.getSkills());
			if (profileDTO.getHobbies() != null)
				profile.setHobbies(profileDTO.getHobbies());

			// Update Address if provided
			if (profileDTO.getAddress() != null) {
				Address address = profile.getAddress();
				if (address == null) {
					address = new Address();
					profile.setAddress(address);
				}
				AddressDto addressDTO = profileDTO.getAddress();
				if (addressDTO.getStreet() != null)
					address.setStreet(addressDTO.getStreet());
				if (addressDTO.getCity() != null)
					address.setCity(addressDTO.getCity());
				if (addressDTO.getState() != null)
					address.setState(addressDTO.getState());
				if (addressDTO.getCountry() != null)
					address.setCountry(addressDTO.getCountry());
				if (addressDTO.getPostalCode() != null)
					address.setPostalCode(addressDTO.getPostalCode());
				if (addressDTO.getLandmark() != null)
					address.setLandmark(addressDTO.getLandmark());
				if (addressDTO.getApartment() != null)
					address.setApartment(addressDTO.getApartment());
				if (addressDTO.getBuilding() != null)
					address.setBuilding(addressDTO.getBuilding());
				if (addressDTO.getZone() != null)
					address.setZone(addressDTO.getZone());
				if (addressDTO.getAdditionalInfo() != null)
					address.setAdditionalInfo(addressDTO.getAdditionalInfo());
			}
		}

		User savedUser = usersRepository.save(existingUser);
		return modelMapper.map(savedUser, UserDto.class);
	}

	//find by userId
	public UserDto getUserById(Long id) throws ResourceNotFoundException {
		User user = usersRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

		return modelMapper.map(user, UserDto.class);
	}

	public void deleteUser(Long id) throws ResourceNotFoundException {
		User user = usersRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

		usersRepository.delete(user); // CascadeType.ALL ensures profile and address are deleted too
	}
	//both save and update
	public UserDto saveOrUpdateUser(Long userId, UserDto userDTO) throws ResourceNotFoundException {
        User user;

        if (userId != null) {
            // Fetch existing user for update
            user = usersRepository.findById(userId)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        } else {
            // Create new user
            user = new User();
        }

        // Set only non-null fields
        if (userDTO.getUsername() != null) user.setUsername(userDTO.getUsername());
        if (userDTO.getEmail() != null) user.setEmail(userDTO.getEmail());
        if (userDTO.getPhone() != null) user.setPhone(userDTO.getPhone());
        
        if (userDTO.getNationality() != null) user.setNationality(userDTO.getNationality());

        // Handle profile
        if (userDTO.getProfile() != null) {
            Profile profile = user.getProfile();
            if (profile == null) {
                profile = new Profile();
                user.setProfile(profile);
            }
            ProfileDto profileDTO = userDTO.getProfile();
            if (profileDTO.getFirstName() != null) profile.setFirstName(profileDTO.getFirstName());
            if (profileDTO.getLastName() != null) profile.setLastName(profileDTO.getLastName());
            if (profileDTO.getHobbies() != null) profile.setHobbies(profileDTO.getHobbies());

            // Handle address
            if (profileDTO.getAddress() != null) {
                Address address = profile.getAddress();
                if (address == null) {
                    address = new Address();
                    profile.setAddress(address);
                }
                AddressDto addressDTO = profileDTO.getAddress();
                if (addressDTO.getStreet() != null) address.setStreet(addressDTO.getStreet());
                if (addressDTO.getBuilding() != null) address.setBuilding(addressDTO.getBuilding());
                if (addressDTO.getZone() != null) address.setZone(addressDTO.getZone());
                if (addressDTO.getAdditionalInfo() != null) address.setAdditionalInfo(addressDTO.getAdditionalInfo());
            }
        }

        User savedUser = usersRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }


	public List<UserDto> showUserNameDescendingorder(){
		
		List<User> allByOrderByUsernameDesc = usersRepository.findAllByOrderByUsernameDesc();
		
		if(CollectionUtils.isEmpty(allByOrderByUsernameDesc)) {
		return null;
		
	}else {
		return allByOrderByUsernameDesc.stream().map(ca->modelMapper.map(ca, UserDto.class)).toList();
	}
	
	
}
	
	
	public List<UserDto> getAllUsersSortedDyanmacally(String field) {
	    List<User> users = usersRepository.findAll(Sort.by(Sort.Direction.DESC, field));
	    return users.stream()
	                .map(user -> modelMapper.map(user, UserDto.class))
	                .collect(Collectors.toList());
	}
	
	
	
	public List<UserDto> getActiveUsersSortedDesc(String sortField) {
	    List<User> activeUsers = usersRepository.findByStatus(
	            UserConstants.ACTIVE_STATUS,
	            Sort.by(Sort.Direction.DESC, sortField)
	    );

	    return activeUsers.stream()
	    		.map(ca->modelMapper.map(ca, UserDto.class)).toList();
	            
	          
	}
	public List<UserDto> getActiveUsersSortedASC(String sortField) {
	    List<User> activeUsers = usersRepository.findByStatus(
	            UserConstants.ACTIVE_STATUS,
	            Sort.by(Sort.Direction.ASC, sortField)
	    );

	    return activeUsers.stream()
	    		.map(ca->modelMapper.map(ca, UserDto.class)).toList();
	            
	          
	}
	
	
	

	public List<UserBookDto> gstByTitleStartendDate(String title, String startDatestr, String endDatestr){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate startDate = null;
		LocalDate endDate = null;
		if(Objects.nonNull(startDatestr)  && !startDatestr.isBlank() ) {
			startDate=LocalDate.parse(startDatestr, formatter);
		}
			
		if(Objects.nonNull(endDatestr)  && ! endDatestr.isBlank()) {
			endDate=LocalDate.parse(endDatestr, formatter);
		}
		
		
		List<Object[]> byTitlestartendDate = usersRepository.findByTitlestartendDate(title, startDate, endDate);
	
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
		 List<Object[]> authorstartendDate = usersRepository.findByauthorStartendDate(authour, startDate, endDate);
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

	
	
	}

	
	
	
	
	
	
	
