package com.rays.ctl;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.ORSResponse;
import com.rays.dto.UserDTO;
import com.rays.form.LoginForm;
import com.rays.form.UserRegistrationForm;
import com.rays.service.UserService;

@RestController
@RequestMapping("/Auth")
public class LoginCtl extends BaseCtl {

	@Autowired
	private UserService userService;

	@PostMapping("login")
	public ORSResponse login(@RequestBody @Valid LoginForm form, BindingResult bindingResult, HttpSession session) {

		ORSResponse res = new ORSResponse();

		res = validate(bindingResult);

		if (!res.isSuccess()) {
			return res;
		}

		UserDTO dto = (UserDTO) form.getDto();

		dto = userService.authenticate(dto.getLogin(), dto.getPassword());

		if (dto != null) {
			session.setAttribute("user", dto);
			res.addData(dto);
			res.addMessage("user login successfully");
		} else {
			res.setSuccess(false);
			res.addMessage("invalid login or password");
		}

		return res;

	}

	@PostMapping("signUp")
	public ORSResponse save(@RequestBody @Valid UserRegistrationForm form, BindingResult bindingResult) {

		ORSResponse res = new ORSResponse();

		res = validate(bindingResult);

		if (res.isSuccess() == false) {
			return res;
		}

		UserDTO dto = (UserDTO) form.getDto();

		try {
			userService.add(dto);
			res.addMessage("user registration successfully");
			res.addData(dto);
		} catch (RuntimeException e) {
			res.addMessage(e.getMessage());
			res.setSuccess(false);
		}

		return res;

	}

	@GetMapping("logout")
	public ORSResponse logout(HttpSession session) {

		session.invalidate();

		ORSResponse res = new ORSResponse();

		res.setSuccess(true);

		res.addMessage("user logout successfully");

		return res;
	}

}
