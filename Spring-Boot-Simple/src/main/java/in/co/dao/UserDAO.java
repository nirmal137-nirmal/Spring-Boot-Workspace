package in.co.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import in.co.dto.RoleDTO;
import in.co.dto.UserDTO;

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

		entityManager.remove(dto);
	}

	public UserDTO findByPk(long id) {

		UserDTO dto = entityManager.find(UserDTO.class, id);

		return dto;

	}

	public UserDTO findByUniqueColumn(String attribute, Object value) {

		UserDTO dto = null;

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();
		CriteriaQuery<UserDTO> criteriaQuery = builder.createQuery(UserDTO.class);

		Root<UserDTO> qRoot = criteriaQuery.from(UserDTO.class);

		Predicate condition = builder.equal(qRoot.get(attribute), value);

		criteriaQuery.where(condition);

		TypedQuery<UserDTO> query = entityManager.createQuery(criteriaQuery);

		List<UserDTO> list = query.getResultList();

		if (list.size() == 1) {
			dto = new UserDTO();
			dto = list.get(0);
		}

		return dto;

	}

}
