package com.rays.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserDAO userDao;

	@Transactional
	public int add(UserDTO dto) {
		return userDao.add(dto);
	}

	@Transactional
	public void update(UserDTO dto) {
		userDao.update(dto);
	}

	@Transactional
	public void delete(int id) {
		userDao.delete(id);
	}

}
