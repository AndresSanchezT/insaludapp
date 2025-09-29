package com.andrestdev.pruebatecnica_insalud.controller;


import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import com.andrestdev.pruebatecnica_insalud.model.entities.Empleado;
import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;
import com.andrestdev.pruebatecnica_insalud.service.AtencionService;
import com.andrestdev.pruebatecnica_insalud.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api")
public class AtencionController {

    @Autowired
    private AtencionService atencionService;

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/atenciones")
    public ResponseEntity<List<Atencion>> ListarAtenciones() {
        List<Atencion> atenciones = atencionService.listarAtenciones();
        return ResponseEntity.ok(atenciones);
    }

    @PostMapping("/atenciones")
    public ResponseEntity<Atencion> CrearAtencion(@RequestBody Atencion atencion) {
        Atencion nuevaAtencion = atencionService.crearAtencion(atencion);
        return ResponseEntity.ok(nuevaAtencion);
    }

    @GetMapping("/atenciones/{id}")
    public ResponseEntity<Atencion> obtenerAtencion(@PathVariable int id) {
        Optional<Atencion> atencion = atencionService.obtenerAtencionPorId(id);
        if (atencion.isPresent()) {
            return ResponseEntity.ok(atencion.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/atenciones/{id}")
    public ResponseEntity<Atencion> actualizarAtencion(@PathVariable int id, @RequestBody Atencion atencion) {
        Optional<Atencion> atencionEncontrada = atencionService.obtenerAtencionPorId(id);

        if (atencionEncontrada.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        atencion.setId(id);
        Atencion atencionActualizada = atencionService.modificarAtencion(atencion);
        return ResponseEntity.ok(atencionActualizada);
    }

    @DeleteMapping("/atenciones/{id}")
    public ResponseEntity<Atencion> eliminarAtencion(@PathVariable int id) {
        Optional<Atencion> atencion = atencionService.obtenerAtencionPorId(id);
        if (atencion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Atencion atencionEliminado = atencion.get();
        atencionService.eliminarAtencion(id);
        return ResponseEntity.ok(atencionEliminado);
    }


    @GetMapping("/atenciones/mias")
    public ResponseEntity<List<Atencion>> ListarAtencionesPorPaciente(int id) {
        Optional<Paciente> pacienteEncontrado = pacienteService.obtenerPacientePorId(id);

        if (pacienteEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<Atencion> atenciones = atencionService.listarAtencionesPorIdPaciente(id);
        return ResponseEntity.ok(atenciones);
    }

}
