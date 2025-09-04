package com.inventory.inventory_system.controller;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import com.inventory.inventory_system.config.JwtUtil;
import com.inventory.inventory_system.entity.Role;
import com.inventory.inventory_system.entity.User;
import com.inventory.inventory_system.repository.RoleRepository;
import com.inventory.inventory_system.repository.UserRepository;
import com.inventory.inventory_system.request.LoginRequest;
import com.inventory.inventory_system.request.RegisterRequest;
import com.inventory.inventory_system.response.JwtResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
     @Autowired
	private AuthenticationManager authenticationManager;
     @Autowired
     private UserDetailsService userDetailsService;
     @Autowired
     private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        if (userRepository.findByUserName(request.getUserName()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }


        User user = new User();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<Role> userRoles = new HashSet<>();

        Set<String> incomingRoles = request.getRoles();

        if (incomingRoles == null || incomingRoles.isEmpty()) {
            // 🔁 Default to EMPLOYEE
            Role defaultRole = roleRepository.findByName("EMPLOYEE")
                    .orElseGet(() -> roleRepository.save(new Role("EMPLOYEE")));
            userRoles.add(defaultRole);
        } else {
            for (String roleName : incomingRoles) {
                Role role = roleRepository.findByName(roleName)
                        .orElseGet(() -> roleRepository.save(new Role(roleName)));
                userRoles.add(role);
            }
        }

        user.setRoles(userRoles);
        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully");
    }
    


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    	System.out.println("🔁 Inside Controller /login endpoint,555555555555555555555555555");

    //	System.out.println("Counting "+ SecurityContextHolder.getInitializeCount());
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword())
            );

            String token = jwtUtil.generateToken(auth);

            return ResponseEntity.ok(new JwtResponse(
                    token,
                    request.getUserName(),
                    auth.getAuthorities().stream()
                            .map(GrantedAuthority::getAuthority)
                            .collect(Collectors.toList())
            ));
        }
        catch(BadCredentialsException ex)
        {
        	
        	
        	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Bad credentials");
        }
        catch (Exception ex) {
        	 ex.printStackTrace(); 
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }
}
