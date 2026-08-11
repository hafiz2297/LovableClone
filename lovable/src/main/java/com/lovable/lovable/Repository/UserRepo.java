package com.lovable.lovable.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<com.lovable.lovable.entity.User,Long> {
    UserDetails findByEmail(String username);
}
