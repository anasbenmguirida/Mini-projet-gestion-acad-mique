package org.example.first_boot_data.service;

import lombok.AllArgsConstructor;
import org.example.first_boot_data.entity.Cour;
import org.example.first_boot_data.repository.ICourRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CourService {

    private final ICourRepository repository ;

    public List<Cour> findAll(){
        return repository.findAll() ;
    }

    public void save(Cour cour){
        repository.save(cour) ;
    }

    public void deleteById(int id){
        repository.deleteById(id);
    }

    public Cour findById(int id){
        Cour cour = repository.findById(id).get();
        return cour ;
    }




}
