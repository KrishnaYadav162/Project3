package in.ky.main.service;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import in.ky.main.entity.UserEntity;

public class CustomUserDetails implements UserDetails{

	private UserEntity userEntity;
	public CustomUserDetails(UserEntity userEntity) {
		this.userEntity=userEntity;
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority("ROLE_"+userEntity.getRole()));
	}

	@Override
	public @Nullable String getPassword() {
		
		return userEntity.getPassword();
	}

	@Override
	public String getUsername() {
		
		return userEntity.getUsername();
	}
	
}
