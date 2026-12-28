package com.rays.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.rays.dto.RoleDTO;

@Repository
public class RoleDAO {

	@PersistenceContext
	private EntityManager entityManager;

	public long add(RoleDTO dto) {
		entityManager.persist(dto); // persist method is used to saved record
		return dto.getId();
	}

	public void update(RoleDTO dto) {
		entityManager.merge(dto); // merge method is used to update record
	}

	public void delete(long id) {
		RoleDTO dto = findByPk(id);
		entityManager.remove(dto); // remove method is used to delete record
	}

	public RoleDTO findByPk(long id) {
		RoleDTO dto = entityManager.find(RoleDTO.class, id); // find method is to search by id
		return dto;
	}

}
