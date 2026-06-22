package com.example.authenticationPrac.entity;


import java.util.Collection;
import java.util.Date;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column private String name;
    @Column (unique=true) private String email;
    @Column (unique=true) private String username;
    @Column private String password;
    @Column private boolean is_login;
    @Column private boolean isAccountLocked; 
    @Column private Date createdAt;
    @Column private Date lastLogin;
    @Column private int checkLogin;
    @Column private Date accountLockedAt;
//    @Column private Date accountLockedAt;
//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		// TODO Auto-generated method stub
//		return null;
//	}
}