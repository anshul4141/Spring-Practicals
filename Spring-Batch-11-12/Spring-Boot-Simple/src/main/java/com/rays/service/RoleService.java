package com.rays.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.RoleDAO;
import com.rays.dto.RoleDTO;

@Service
@Transactional
public class RoleService {

	@Autowired
	private RoleDAO roleDao;

	@Transactional(propagation = Propagation.REQUIRED)
	public long add(RoleDTO dto) {

		RoleDTO existDTO = findByName(dto.getName());

		if (existDTO != null) {
			throw new RuntimeException("role name is already exist");
		}

		roleDao.add(dto);
		return dto.getId();
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(RoleDTO dto) {

		RoleDTO existDTO = findByName(dto.getName());

		if (existDTO != null && existDTO.getId() != dto.getId()) {
			throw new RuntimeException("role name is already exist");
		}

		roleDao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(long id) {
		roleDao.delete(id);
	}

	@Transactional(readOnly = true)
	public RoleDTO findByPk(long id) {
		RoleDTO dto = roleDao.findByPk(id);
		return dto;
	}

	@Transactional(readOnly = true)
	public RoleDTO findByName(String name) {

		RoleDTO dto = roleDao.findByUniqueColumn("name", name);

		return dto;

	}

	@Transactional(readOnly = true)
	public List<RoleDTO> search(RoleDTO dto, int pageNo, int pageSize) {
		return roleDao.search(dto, pageNo, pageSize);
	}

}
