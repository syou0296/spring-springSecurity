package Auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private authService authService;
	
//	@GetMapping("/login");
	public void login() {
		System.out.println("login success");
	}
	
//	@GetMapping("/error");
	public void error() {
		System.out.println("error");
	}
}
