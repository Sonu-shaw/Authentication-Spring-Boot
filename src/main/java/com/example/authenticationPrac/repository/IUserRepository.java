package com.example.authenticationPrac.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.authenticationPrac.entity.User;


@Repository
public interface IUserRepository extends JpaRepository<User, Long>
{
	User findByUsername(String username);
	
    @Query("SELECT u FROM User u WHERE u.accountLockedAt IS NOT NULL AND u.accountLockedAt < :currentDate")
    List<User> findByAccountLockedAtIsNotNullAndAccountLockedAtBefore(@Param("currentDate") Date currentDate);

}