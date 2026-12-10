package com.example.fittrack.core.security;

import com.example.fittrack.core.model.enums.PersonType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

public final class ApplicationUserDetails implements UserDetails {
    private final String emailAddress;
    private final String passwordHash;
    private final PersonType type;

    public ApplicationUserDetails(final String emailAddress, final String passwordHash, final PersonType type) {
        this.emailAddress = emailAddress;
        this.passwordHash = passwordHash;
        this.type = type;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + this.type.name()));
    }

    @Override
    public String getPassword() {
        return this.passwordHash;
    }

    @Override
    public String getUsername() {
        return this.emailAddress;
    }
}
