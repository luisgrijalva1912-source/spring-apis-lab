package com.lab.apis.controller;

import com.lab.apis.model.Estudiante;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private List<Estudiante> estudiantes = new ArrayList<>();
public EstudianteController() {

    estudiantes.add(new Estudiante(
        1,
        "Carlos",
        "Lopez",
        "Ingenieria en Sistemas",
        21
    ));

    estudiantes.add(new Estudiante(
        2,
        "Maria",
        "Gonzalez",
        "Arquitectura",
        20
    ));

    estudiantes.add(new Estudiante(
        3,
        "Jose",
        "Ramirez",
        "Administracion",
        23
    ));

    estudiantes.add(new Estudiante(
        4,
        "Ana",
        "Martinez",
        "Ingenieria Industrial",
        22
    ));

    estudiantes.add(new Estudiante(
        5,
        "Luis",
        "Perez",
        "Derecho",
        19
    ));
}
@GetMapping
public List<Estudiante> obtenerEstudiantes() {
    return estudiantes;
}
@GetMapping("/{id}")
public Estudiante obtenerEstudiantePorId(@PathVariable int id) {

    for (Estudiante estudiante : estudiantes) {

        if (estudiante.getId() == id) {
            return estudiante;
        }
    }

    return null;
}
@PostMapping
public Estudiante agregarEstudiante(@RequestBody Estudiante estudiante) {

    estudiantes.add(estudiante);

    return estudiante;
}
@PutMapping("/{id}")
public Estudiante actualizarEstudiante(
        @PathVariable int id,
        @RequestBody Estudiante estudianteActualizado) {

    for (Estudiante estudiante : estudiantes) {

        if (estudiante.getId() == id) {
            estudiante.setNombre(estudianteActualizado.getNombre());
            estudiante.setApellido(estudianteActualizado.getApellido());
            estudiante.setCarrera(estudianteActualizado.getCarrera());
            estudiante.setEdad(estudianteActualizado.getEdad());

            return estudiante;
        }
    }

    return null;
}
@PatchMapping("/{id}")
public Estudiante actualizarEstudianteParcial(
        @PathVariable int id,
        @RequestBody Map<String, Object> cambios) {

    for (Estudiante estudiante : estudiantes) {

        if (estudiante.getId() == id) {

            if (cambios.containsKey("nombre")) {
                estudiante.setNombre((String) cambios.get("nombre"));
            }

            if (cambios.containsKey("apellido")) {
                estudiante.setApellido((String) cambios.get("apellido"));
            }

            if (cambios.containsKey("carrera")) {
                estudiante.setCarrera((String) cambios.get("carrera"));
            }

            if (cambios.containsKey("edad")) {
                estudiante.setEdad(
                    ((Number) cambios.get("edad")).intValue()
                );
            }

            return estudiante;
        }
    }

    return null;
}
@DeleteMapping("/{id}")
public Estudiante eliminarEstudiante(@PathVariable int id) {

    for (Estudiante estudiante : estudiantes) {

        if (estudiante.getId() == id) {
            estudiantes.remove(estudiante);
            return estudiante;
        }
    }

    return null;
}
}
//Iniciar la pagina: .\mvnw.cmd spring-boot:run