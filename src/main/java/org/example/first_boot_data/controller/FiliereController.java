package org.example.first_boot_data.controller;

import org.example.first_boot_data.entity.Cour;
import org.example.first_boot_data.entity.Filiere;
import org.example.first_boot_data.repository.ICourRepository;
import org.example.first_boot_data.repository.IIfiliereRepository;
import org.example.first_boot_data.service.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService ;
    public FiliereController(FiliereService filiereService ){
        this.filiereService = filiereService  ;
    }

    @GetMapping("/all")
    public String getAll(Model model){
        List<Filiere> filieres = filiereService.findAll() ;
        model.addAttribute("filieres" , filieres);
        return "filiere/list" ;
    }

    @GetMapping("/ajouter")
    public String save(Model model){
        return "filiere/form" ;
    }

    @PostMapping("/save")
    public String saveCour(@ModelAttribute Filiere filiere , Model model){
        this.filiereService.save(filiere);
        return "redirect:/filieres/all" ;
    }


    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable int id){
        this.filiereService.deleteById(id);
        return "redirect:/filieres/all" ;
    }

    @GetMapping("/edit/{id}")
    public String editFiliere(@PathVariable int id, Model model) {
        Filiere filiere = filiereService.findById(id);
        model.addAttribute("filiere", filiere);
        return "filiere/edit";
    }

    @GetMapping("/et-eleves")
    public String eleveParFiliere(Model model){
        List<Filiere> filieres = filiereService.findAllWithEleves();
        model.addAttribute("filieres", filieres);
        return "filiere/filieres-avec-eleves";
    }
}
