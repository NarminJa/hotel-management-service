package com.example.hotelservicelostandfound.repository;

import com.example.hotelservicelostandfound.entity.LostAndFoundEntity;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostAndFoundRepository extends JpaRepository <LostAndFoundEntity,Long>{
}
