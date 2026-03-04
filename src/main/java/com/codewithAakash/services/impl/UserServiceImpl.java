package com.codewithAakash.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import com.codewithAakash.playload.UserDto;
import com.codewithAakash.entites.User;
import com.codewithAakash.exception.ResoureNotExpection;
import com.codewithAakash.services.UserService;
import com.codewithAakash.repositories.*;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
     @Autowired
	 private UserRepo userRepo;
     @Autowired
     private ModelMapper modelMapper;
	@Override
	public UserDto createUser(UserDto userDto) {
		User user=this.dtoToUser(userDto);
		User savedUser=this.userRepo.save(user);
		return this.userToDto(savedUser);
	}

   @Override
   public UserDto updateUser(UserDto userDto, Integer userId) {
	    User user = this.userRepo.findById(userId)
	        .orElseThrow(() -> new ResoureNotExpection("user", "Id", userId));
	    
	    user.setName(userDto.getName());
	    user.setEmail(userDto.getEmail());
	    user.setAbout(userDto.getAbout());
	    user.setPassword(userDto.getPassword());

	    User saved = this.userRepo.save(user);
	    return this.userToDto(saved);
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User user=this.userRepo.findById(userId).orElseThrow(()-> new ResoureNotExpection("user","Id",userId));
		return this.userToDto(user);
	}

	@Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deletUser(Integer userId) {
		// TODO Auto-generated method stub

	}
	public User dtoToUser(UserDto userDto) {
	    User user = this.modelMapper.map(userDto, User.class);
	    return user;
	}

	public UserDto userToDto(User user) {
	    UserDto userDto = this.modelMapper.map(user, UserDto.class);
	    return userDto;
	
	}


}
