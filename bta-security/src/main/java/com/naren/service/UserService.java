package com.naren.service;

import com.naren.entity.User;
import com.naren.entity.UserModel;

import java.util.List;

public interface UserService {
	
	User createUser(UserModel user);
	
	User readUser();
	
	User updateUser(UserModel user);
	
	void deleteUser();
	
	User getLoggedInUser();

    List<UserModel> readAllUsers();
}
