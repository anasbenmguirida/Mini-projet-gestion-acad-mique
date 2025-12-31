package org.example.first_boot_data.service;

import lombok.AllArgsConstructor;
import org.example.first_boot_data.entity.Filiere;
import org.example.first_boot_data.repository.IIfiliereRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class FiliereService {

    private final IIfiliereRepository repository ;


    public List<Filiere> findAll(){
        return repository.findAll() ;
    }

    public void save(Filiere filiere){
        repository.save(filiere) ;
    }

    public void deleteById(int id){
        repository.deleteById(id);
    }

    public Filiere findById(int id){
        Filiere filiere  = repository.findById(id).orElse(null) ;
        return filiere ;
    }

    public List<Filiere> findAllWithEleves() {
        return repository.findAllWithEleves();
    }



}
