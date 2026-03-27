package com.cultiv.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(
        securedEnabled = true,
        jsr250Enabled = true,
        prePostEnabled = true
)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .cors()
                .and()
                .csrf()
                .disable()
                .exceptionHandling()
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeRequests()
                // Public endpoints
                .antMatchers("/api/auth/**").permitAll()
                .antMatchers("/api/public/**").permitAll()
                .antMatchers("/", "/favicon.ico", "/**/*.png", "/**/*.gif", "/**/*.svg", "/**/*.jpg", "/**/*.html", "/**/*.css", "/**/*.js").permitAll()
                // Registration endpoints (public)
                .antMatchers(HttpMethod.POST, "/api/farm/register").permitAll()
                .antMatchers(HttpMethod.POST, "/api/agro/register").permitAll()
                // Login endpoints (public)
                .antMatchers(HttpMethod.POST, "/api/farm/login").permitAll()
                .antMatchers(HttpMethod.POST, "/api/admin/login").permitAll()
                .antMatchers(HttpMethod.POST, "/api/agro/login").permitAll()
                // Farmer endpoints
                .antMatchers(HttpMethod.GET, "/api/farm/**").permitAll()
                .antMatchers(HttpMethod.POST, "/api/farm/**").hasAnyRole("FARMER", "ADMIN")
                .antMatchers(HttpMethod.PUT, "/api/farm/**").hasAnyRole("FARMER", "ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/farm/**").hasAnyRole("FARMER", "ADMIN")
                // Agro endpoints
                .antMatchers(HttpMethod.GET, "/api/agro/**").permitAll()
                .antMatchers(HttpMethod.POST, "/api/agro/**").hasAnyRole("AGROAGENCY", "ADMIN")
                .antMatchers(HttpMethod.PUT, "/api/agro/**").hasAnyRole("AGROAGENCY", "ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/agro/**").hasAnyRole("AGROAGENCY", "ADMIN")
                // Admin endpoints
                .antMatchers("/api/admin/**").hasRole("ADMIN")
                // Weather endpoints
                .antMatchers("/api/weather/**").permitAll()
                // All other requests require authentication
                .anyRequest().authenticated()
                .and()
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
    }
}
