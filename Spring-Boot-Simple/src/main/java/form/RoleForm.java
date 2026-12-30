package form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

import in.co.common.BaseDTO;
import in.co.common.BaseForm;
import in.co.dto.RoleDTO;

public class RoleForm extends BaseForm {

	@NotEmpty(message = "role name is required")
	@Pattern(regexp = "^[^-\\s][\\p{L} .'-]+$", message = "role name contain alphabates only")
	private String name;

	@NotEmpty(message = "description is required")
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