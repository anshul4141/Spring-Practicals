package com.rays.service;

import java.util.List;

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

	public UserDTO findbyPk(int id) {
		return userDao.findbyPk(id);
	}

	public UserDTO findbyLogin(String login) {
		return userDao.findbyLogin(login);
	}

	public UserDTO authenticate(String login, String password) {
		return userDao.authenticate(login, password);
	}

	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
		return userDao.search(dto, pageNo, pageSize);
	}

}
