package com.cursos.front;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

// Faz as chamadas HTTP para a API de cursos
@Service
public class CursoService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${api.cursos.url}")
    private String apiUrl;

    public List<Curso> listar() {
        Curso[] cursos = restTemplate.getForObject(apiUrl, Curso[].class);
        return cursos == null ? List.of() : Arrays.asList(cursos);
    }

    public Curso buscarPorId(int id) {
        return restTemplate.getForObject(apiUrl + "/" + id, Curso.class);
    }

    public void criar(Curso curso) {
        restTemplate.postForObject(apiUrl, curso, Curso.class);
    }

    public void atualizar(int id, Curso curso) {
        restTemplate.put(apiUrl + "/" + id, curso);
    }

    public void deletar(int id) {
        restTemplate.delete(apiUrl + "/" + id);
    }
}
