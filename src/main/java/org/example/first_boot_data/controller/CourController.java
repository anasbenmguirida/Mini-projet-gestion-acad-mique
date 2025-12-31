package org.example.first_boot_data.controller;

import org.example.first_boot_data.entity.Cour;
import org.example.first_boot_data.entity.Eleve;
import org.example.first_boot_data.entity.Filiere;
import org.example.first_boot_data.repository.ICourRepository;
import org.example.first_boot_data.repository.IIfiliereRepository;
import org.example.first_boot_data.service.CourService;
import org.example.first_boot_data.service.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/cours")
public class CourController {
    private final CourService courService ;
    private final FiliereService filiereService  ;

    public CourController(CourService courService ,FiliereService filiereService ){
        this.courService = courService;
        this.filiereService = filiereService  ;
    }

    @GetMapping("/all")
    public String getAll(Model model){
        List<Cour> cours = courService.findAll() ;
        model.addAttribute("cours" , cours);
        return "cours/list" ;
    }

    @GetMapping("/ajouter")
    public String save(Model model){
        List<Filiere> filieres = filiereService.findAll() ;
        model.addAttribute("filieres" , filieres) ;
        List<Integer> selectedIds = filieres.stream()
                .map(Filiere::getId)
                .collect(Collectors.toList());
        model.addAttribute("selectedFiliereIds", selectedIds);

        return "cours/form" ;
    }

    @PostMapping("/save")
    public String saveCour(@ModelAttribute @Validated Cour cour){
        this.courService.save(cour);
        return "redirect:/cours/all" ;
    }


    @GetMapping("/delete/{id}")
    public String deleteCour(@PathVariable int id){
        this.courService.deleteById(id);
        return "redirect:/cours/all" ;
    }

    @GetMapping("/edit/{id}")
    public String editCour(@PathVariable int id, Model model) {
        Cour cour = courService.findById(id);
        List<Filiere> allFilieres = filiereService.findAll();
        List<Integer> selectedIds = cour.getFilieres().stream()
                .map(Filiere::getId)
                .collect(Collectors.toList());
        model.addAttribute("selectedFiliereIds", selectedIds);
        model.addAttribute("cour", cour);
        model.addAttribute("allFilieres", allFilieres);
        return "cours/edit";
    }



}
