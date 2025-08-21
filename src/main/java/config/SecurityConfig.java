package config;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {

	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	return http.build();
}
	
}
