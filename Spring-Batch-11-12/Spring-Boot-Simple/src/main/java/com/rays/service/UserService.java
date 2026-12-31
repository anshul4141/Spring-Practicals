package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
@Transactional
public class UserService {

	@Autowired
	private UserDAO userDao;

	@Transactional(propagation = Propagation.REQUIRED)
	public long add(UserDTO dto) {

		UserDTO existDTO = findByLogin(dto.getLogin());

		if (existDTO != null) {
			throw new RuntimeException("login is already exist");
		}

		userDao.add(dto);
		return dto.getId();
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(UserDTO dto) {

		UserDTO existDTO = findByLogin(dto.getLogin());

		if (existDTO != null && existDTO.getId() != dto.getId()) {
			throw new RuntimeException("login is already exist");
		}

		userDao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(long id) {
		userDao.delete(id);
	}

	@Transactional(readOnly = true)
	public UserDTO findByPk(long id) {
		UserDTO dto = userDao.findByPk(id);
		return dto;
	}

	@Transactional(readOnly = true)
	public UserDTO findByLogin(String login) {
		UserDTO dto = userDao.findByUniqueColumn("login", login);
		return dto;
	}

	@Transactional(readOnly = true)
	public UserDTO authenticate(String login, String password) {

		UserDTO dto = findByLogin(login);

		if (dto != null && dto.getPassword().equals(password)) {
			return dto;
		}
		return null;
	}

	@Transactional(readOnly = true)
	public List<UserDTO> search(UserDTO dto, int pageNo, int pageSize) {
		return userDao.search(dto, pageNo, pageSize);
	}

}
