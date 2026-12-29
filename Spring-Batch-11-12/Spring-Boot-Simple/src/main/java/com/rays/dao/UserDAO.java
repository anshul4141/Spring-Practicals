package com.rays.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

@Repository
public class UserDAO {

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	private RoleDAO roleDao;

	public void populate(UserDTO dto) {

		RoleDTO rdto = roleDao.findByPk(dto.getRoleId());

		dto.setRoleName(rdto.getName());

	}

	public long add(UserDTO dto) {

		populate(dto);

		entityManager.persist(dto);

		return dto.getId();

	}

	public void update(UserDTO dto) {

		populate(dto);

		entityManager.merge(dto);

	}

	public void delete(long id) {

		UserDTO dto = findByPk(id);

		entityManager.merge(dto);

	}

	public UserDTO findByPk(long id) {

		UserDTO dto = entityManager.find(UserDTO.class, id);

		return dto;

	}

}
