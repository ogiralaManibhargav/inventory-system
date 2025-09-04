package com.inventory.inventory_system.config;

import com.inventory.inventory_system.entity.User;
import com.inventory.inventory_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		 User user = userRepository.findByUserNameOrEmail(usernameOrEmail,usernameOrEmail)
	                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		Set<GrantedAuthority> authorities = new HashSet<>();

		user.getRoles().forEach(role -> {
			authorities.add(new SimpleGrantedAuthority(role.getName())); // ROLE_ADMIN
			role.getPermissions().forEach(perm ->
					authorities.add(new SimpleGrantedAuthority(perm.getName())) // PRODUCT_CREATE
			);
		});
	        return new CustomUserDetails(user);

	
}
}