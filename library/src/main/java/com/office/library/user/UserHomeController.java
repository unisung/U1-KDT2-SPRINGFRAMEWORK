package com.office.library.user;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user") // localhost:8080/library/user/
public class UserHomeController {

//	@RequestMapping(value = {"", "/"}, method = RequestMethod.GET)
	@GetMapping({"", "/"})
	public String home() {
		System.out.println("[UserHomeController] home()");
		String nextPage = "user/home"; // WEB-INF/views/user/home.jsp
		return nextPage;
	}
}
