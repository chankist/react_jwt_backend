package com.css.jwtboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.css.jwtboard.entity.SiteUser;

public interface UserRepository extends JpaRepository<SiteUser, Long>{

	Optional<SiteUser> findByUsername(String username);
	
	boolean existsByByUsername(String username);
	
}
