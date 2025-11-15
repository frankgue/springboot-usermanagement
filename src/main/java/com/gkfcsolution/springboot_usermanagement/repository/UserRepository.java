package com.gkfcsolution.springboot_usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gkfcsolution.springboot_usermanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
