package com.cursoapi.repositorio;

import com.cursoapi.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class EstudianteRepositorio {

    private final List<Estudiante> estudiantes = new ArrayList<>(
            List.of(
                    new Estudiante("alejandro", "segovia", "13116", 19),
                    new Estudiante("manuel", "riveros", "14452", 20),
                    new Estudiante("mariana", "flores", "14582", 20)
            )
    );

    public List<Estudiante> buscarTodos() {
        return estudiantes;
    }

}
