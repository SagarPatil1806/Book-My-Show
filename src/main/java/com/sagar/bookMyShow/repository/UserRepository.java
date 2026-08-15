package com.sagar.bookMyShow.repository;

import com.sagar.bookMyShow.modal.Theater;
import com.sagar.bookMyShow.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long>
{

    Optional<User> findByEmail(String email);

    Boolean existsByEmail(String email);


    

}
