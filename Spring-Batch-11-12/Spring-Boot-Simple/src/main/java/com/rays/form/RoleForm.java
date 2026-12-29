package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

import com.rays.common.BaseDTO;
import com.rays.common.BaseFrom;
import com.rays.dto.RoleDTO;

public class RoleForm extends BaseFrom {

	@NotEmpty(message = "role name is required")
	@Pattern(regexp = "^[^-\\s][\\p{L} .'-]+$", message = "role name contain alphabates only")
	private String name;

	@NotEmpty(message = "role description is required")
	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public BaseDTO getDto() {

		RoleDTO dto = (RoleDTO) initDTO(new RoleDTO());

		dto.setName(name);
		dto.setDescription(description);

		return dto;
	}

}
