package com.cursos.front;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestClientException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/cursos";
    }

    // READ - lista todos os cursos
    @GetMapping("/cursos")
    public String listar(Model model) {
        try {
            model.addAttribute("cursos", service.listar());
        } catch (RestClientException e) {
            model.addAttribute("cursos", java.util.List.of());
            model.addAttribute("erro", "Nao foi possivel conectar a API. Ela esta rodando?");
        }
        return "cursos/lista";
    }

    // formulario vazio para criar
    @GetMapping("/cursos/novo")
    public String novo(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/form";
    }

    // formulario preenchido para editar
    @GetMapping("/cursos/{id}/editar")
    public String editar(@PathVariable int id, Model model, RedirectAttributes redirect) {
        try {
            model.addAttribute("curso", service.buscarPorId(id));
            return "cursos/form";
        } catch (RestClientException e) {
            redirect.addFlashAttribute("erro", "Curso nao encontrado.");
            return "redirect:/cursos";
        }
    }

    // CREATE e UPDATE - se tiver id atualiza, senao cria
    @PostMapping("/cursos")
    public String salvar(@ModelAttribute Curso curso, RedirectAttributes redirect) {
        try {
            if (curso.getId() == null) {
                service.criar(curso);
                redirect.addFlashAttribute("sucesso", "Curso criado!");
            } else {
                service.atualizar(curso.getId(), curso);
                redirect.addFlashAttribute("sucesso", "Curso atualizado!");
            }
        } catch (RestClientException e) {
            redirect.addFlashAttribute("erro", "Erro ao salvar o curso.");
        }
        return "redirect:/cursos";
    }

    // DELETE
    @PostMapping("/cursos/{id}/excluir")
    public String excluir(@PathVariable int id, RedirectAttributes redirect) {
        try {
            service.deletar(id);
            redirect.addFlashAttribute("sucesso", "Curso excluido!");
        } catch (RestClientException e) {
            redirect.addFlashAttribute("erro", "Erro ao excluir o curso.");
        }
        return "redirect:/cursos";
    }
}
