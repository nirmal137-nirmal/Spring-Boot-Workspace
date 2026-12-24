package in.co.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "Test")
public class TestCtl {

	@GetMapping
	public String get() {
		return "get Method..!";
	}

	@PostMapping
	public String post() {
		return "Post method...!";

	}

	@PutMapping
	public String put() {
		return "Put Method...!";
	}

	@DeleteMapping
	public String delete() {
		return "Delete Method...!";
	}

}
