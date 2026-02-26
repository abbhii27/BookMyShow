package com.example.demo.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Show;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
     Optional<Show> findById(Long id); // select * from city where id = :id;
}
