package form;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import in.co.common.BaseDTO;
import in.co.common.BaseForm;
import in.co.dto.UserDTO;

public class UserForm extends BaseForm {

	@NotEmpty(message = "first name is required")
	@Pattern(regexp = "^[a-zA-Z ]+$", message = "First name must contain only alphabets")
	@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
	private String firstName;

	@NotEmpty(message = "last name is required")
	@Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
	@Pattern(regexp = "^[a-zA-Z ]+$", message = "Last name must contain only alphabets")
	private String lastName;

	@NotEmpty(message = "login is required")
	@Email(message = "Please enter a valid email address")
	private String login;

	@NotEmpty(message = "password is required")
	@Size(min = 8, max = 10, message = "Password must be between 8 and 10 characters")
	private String password;

	@NotNull(message = "role id is required")
	private Long roleId;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}


	public BaseDTO getDto() {

		UserDTO dto = (UserDTO) initDTO(new UserDTO());
		dto.setFirstName(firstName);
		dto.setLastName(lastName);
		dto.setLogin(login);
		dto.setPassword(password);
		dto.setRoleId(roleId);

		return dto;
	}
}