package com.example.videoclub.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.videoclub.model.Videoclub;
public interface VideoclubRepository extends JpaRepository<Videoclub, Long> {
}