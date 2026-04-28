package com.hase.cleaning.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.hase.cleaning.security.CustomSuccessHandler;

import jakarta.annotation.PostConstruct;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@PostConstruct
	public void init() {
	    System.out.println("★★★ SecurityConfig 初期化された");
	}	
	
	
    @Bean
    public PasswordEncoder passwordEncoder() {

    	PasswordEncoder encoder = new BCryptPasswordEncoder();
    	System.out.println("★★★ passwordEncoder ここ通った: ");
        System.out.println("★★★ encoded = " + encoder.encode("1234"));
        
        return encoder;
    }	
	
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        System.out.println("★★★ filterChain 呼ばれた");
    	
        http
            .authorizeHttpRequests(auth -> auth
            	.requestMatchers("/css/**", "/js/**").permitAll()                
            	.requestMatchers("/login").permitAll()
            	.requestMatchers("/admin").hasRole("ADMIN")
            	.requestMatchers("/home").hasAnyRole("USER", "ADMIN")
            	.anyRequest().authenticated()
            )
        	.formLogin(form -> form
        	    .loginPage("/login")
        	    .successHandler(new CustomSuccessHandler()) // ←ここ重要
        	    .permitAll()
        	);

        return http.build();
    }
}
