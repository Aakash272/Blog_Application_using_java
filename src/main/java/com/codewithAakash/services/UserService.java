package com.codewithAakash.services;
import java.util.*;

import com.codewithAakash.entites.User;
import com.codewithAakash.playload.UserDto;

public interface UserService {

	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user,Integer userId);
	UserDto getUserById(Integer userId);
	List<UserDto> getAllUser();
	void deletUser(Integer userId);
}
