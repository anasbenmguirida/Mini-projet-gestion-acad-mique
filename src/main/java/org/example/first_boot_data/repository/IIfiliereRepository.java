package org.example.first_boot_data.repository;

import org.example.first_boot_data.entity.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IIfiliereRepository extends JpaRepository<Filiere , Integer> {

    @Query("SELECT DISTINCT f FROM Filiere f LEFT JOIN FETCH f.etudiants")
    List<Filiere> findAllWithEleves();
}
