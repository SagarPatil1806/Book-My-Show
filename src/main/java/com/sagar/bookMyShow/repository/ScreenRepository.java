package com.sagar.bookMyShow.repository;

import com.sagar.bookMyShow.modal.Movie;
import com.sagar.bookMyShow.modal.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ScreenRepository extends JpaRepository<Screen,Long>
{

    List<Screen> findByTheaterId(Long theaterId);


}
