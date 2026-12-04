package com.example.HelloKavya.Repository;

import com.example.HelloKavya.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}