package com.cursoapi.controlador;

import com.cursoapi.model.Estudiante;
import com.cursoapi.servicio.EstudianteServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")

public class EstudianteControlador {

    //crear objeto servicio
    private final EstudianteServicio estudianteServicio;

    //otra inyeccion de dependencias
    public EstudianteControlador(EstudianteServicio estudianteServicio) {
        this.estudianteServicio = estudianteServicio;
    }

    //obtener estudiante
    @GetMapping
    public ResponseEntity<List<Estudiante>> getEstudiantes(){
        return new ResponseEntity<>(estudianteServicio.buscarTodos(), HttpStatus.OK);
    }


    //publicar o aniadir estudiente
    @PostMapping
    public ResponseEntity<String> postEstudiante(@RequestBody Estudiante estudiante){
        //response entity nos muestra el mensaje de estatus, en este caso el de creado por la palabra CREATED
        return new ResponseEntity<>("Hola nuevo estudiante: " + estudiante.getNombre(), HttpStatus.CREATED);
        //return "Hola nuevo estudiante: " + estudiante.getNombre();
    }

    //eliminar estudiante
    @DeleteMapping("{matricula}")
    public String deleteEstudiante(@PathVariable String matricula){
        return "Estudiante eliminado:";
    }

    //actualizar etudiante
    @PutMapping("{matricula}")
    public String actualizarEstudiante(@PathVariable String matricula, @RequestBody Estudiante estudiante){
        return "Hola estudiante actualizado";
    }


}
