package com.etec.escola.Controller;



import com.etec.escola.Models.Professor;
import com.etec.escola.Service.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professor")

public class professorController {

    private final ProfessorService professorService;

    public professorController(ProfessorService professorService) {
        this.professorService = professorService;
    }


    @GetMapping
    public List<Professor> listaDeProfessor(){
        return professorService.buscarProfessor();
    }

    @PostMapping
    public Professor salavarNovoProfessor(@RequestBody Professor dadosProfessor){
        return professorService.salvarProfessor(dadosProfessor);
    }

    @GetMapping("/{id}")
    public Professor buscarProfessorId(@PathVariable Long id){
        return professorService.buscarProfessorId(id);

    }

    @DeleteMapping("/{id}")
    public void excluirProfessorId(@PathVariable Long id){
        professorService.buscarProfessorId(id);

    }
}
