package com.sapient.springboot.config;

import org.springframework.stereotype.Component;

import com.sapient.springboot.jpa.JpaDepartment;
import com.sapient.springboot.model.Department;

@Component
public class DepartmentMapper {

	public Department toModel(JpaDepartment entity) {
		if (entity == null) {
			return null;
		}

		Department department = new Department();
		department.setId(entity.getId());
		department.setName(entity.getName());
		department.setDescription(entity.getDescription());
		return department;
	}

	public JpaDepartment toEntity(Department department) {
		if (department == null) {
			return null;
		}

		JpaDepartment entity = new JpaDepartment();
		entity.setId(department.getId());
		entity.setName(department.getName());
		entity.setDescription(department.getDescription());
		return entity;
	}
}
