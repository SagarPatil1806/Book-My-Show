package com.sagar.bookMyShow.repository;

import com.sagar.bookMyShow.modal.ShowSeat;
import com.sagar.bookMyShow.modal.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheaterRepository extends JpaRepository<Theater,Long>
{

    List<Theater> findByTheaterId(Long theaterId);

    List<Theater> findByCity(String city);


}
