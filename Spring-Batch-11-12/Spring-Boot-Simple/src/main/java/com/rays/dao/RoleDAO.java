package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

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

	public List<RoleDTO> search(RoleDTO dto, int pageNo, int pageSize) {

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();

		CriteriaQuery<RoleDTO> criteriaQuery = builder.createQuery(RoleDTO.class);

		Root<RoleDTO> qRoot = criteriaQuery.from(RoleDTO.class);

		List<Predicate> conditions = new ArrayList<Predicate>();

		if (dto != null) {
			if (dto.getId() != null) {
				conditions.add(builder.equal(qRoot.get("id"), dto.getId()));
			}

			if (dto.getName() != null && dto.getName().length() > 0) {
				conditions.add(builder.like(qRoot.get("name"), dto.getName()));
			}

			if (dto.getDescription() != null && dto.getDescription().length() > 0) {
				conditions.add(builder.like(qRoot.get("description"), dto.getDescription()));
			}
		}

		criteriaQuery.where(conditions.toArray(new Predicate[conditions.size()]));

		TypedQuery<RoleDTO> query = entityManager.createQuery(criteriaQuery);

		if (pageSize > 0) {
			query.setFirstResult(pageNo * pageSize);
			query.setMaxResults(pageSize);
		}

		List<RoleDTO> list = query.getResultList();

		return list;

	}

	public RoleDTO findByUniqueColumn(String attribute, String value) {

		RoleDTO dto = null;

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();

		CriteriaQuery<RoleDTO> criteriaQuery = builder.createQuery(RoleDTO.class);

		Root<RoleDTO> qRoot = criteriaQuery.from(RoleDTO.class);

		Predicate condition = builder.equal(qRoot.get(attribute), value);

		criteriaQuery.where(condition);

		TypedQuery<RoleDTO> query = entityManager.createQuery(criteriaQuery);

		List<RoleDTO> list = query.getResultList();

		if (list.size() == 1) {
			dto = new RoleDTO();
			dto = list.get(0);
		}

		return dto;

	}

}
