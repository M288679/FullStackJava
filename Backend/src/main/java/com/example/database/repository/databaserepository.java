package com.example.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.database.entity.databaseEntity;

@Repository
public interface databaserepository extends JpaRepository<databaseEntity,Integer> {

}
