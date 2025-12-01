package com.megamart.auth_service.security;

import com.megamart.auth_service.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final User user;




    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;  // For real-world, add logic if needed
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;  // Add logic if needed
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;  // Add logic if needed
    }

    @Override
    public boolean isEnabled() {
        return true;  // You can add "active" field later
    }
}
