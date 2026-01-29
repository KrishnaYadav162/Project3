package in.ky.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController {
	
	@GetMapping("/public/info")
	public String publicInfo() {
		return " Public - No Login Required";
	}
	
	@GetMapping("/user/info")
	public String userInfo() {
		return "User Area -USER or ADMIN can access";
	}
	
	@GetMapping("/admin/info")
	public String adminInfo() {
		
		return "Admin area - Only ADMIN can access";
	}

}
