package com.cursoapi.controlador;

import com.cursoapi.model.Estudiante;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")

public class EstudianteControlador {

    //obtener estudiante
    @GetMapping
    public String getEstudiante(){
        return "Hola Chiquillos";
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

}
