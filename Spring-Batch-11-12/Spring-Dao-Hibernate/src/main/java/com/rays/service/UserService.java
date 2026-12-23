package com.rays.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserDAO userDao;

	@Transactional(propagation = Propagation.REQUIRED)
	public int add(UserDTO dto) {
		return userDao.add(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(UserDTO dto) {
		userDao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(int id) {
		userDao.delete(id);
	}

	@Transactional(readOnly = true)
	public UserDTO findByPk(int pk) {
		return userDao.findByPk(pk);
	}

}
