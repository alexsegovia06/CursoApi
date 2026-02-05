package com.cursoapi.servicio;

import com.cursoapi.model.Estudiante;
import com.cursoapi.repositorio.EstudianteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EstudianteServicio {

    private final EstudianteRepositorio estudianteRepositorio;

    //MAGIA DE SPRING BOOT, INYECCION DE DEPENDENCIAS, JALAR TODO DE UNO A OTRO
    //CONTEXTO: DONDE ESTAN LOS OBJETOS
    public EstudianteServicio(EstudianteRepositorio estudianteRepositorio) {
        this.estudianteRepositorio = estudianteRepositorio;
    }

    public List<Estudiante> buscarTodos(){
        return estudianteRepositorio.buscarTodos();
    }


}
