package com.example.App_tienda.controlador;


import com.example.App_tienda.entidad.Mensaje;
import com.example.App_tienda.servicio.MensajeServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("mensajes")
@CrossOrigin(origins = "http://localhost:4200")
public class MensajeControlador {


    @Autowired
    private MensajeServicio mensajeServicio;

    @GetMapping
    public List<Mensaje> leer() {
        return mensajeServicio.mostrarMensajes();
    }

    @GetMapping("/{id}")
    public Optional<Mensaje> buscarMensajePorId(@PathVariable Long id) {
        return mensajeServicio.buscarMensajePorId(id);
    }

    @PostMapping("/guardar")
    public Mensaje guardarMensaje(@RequestBody Mensaje mensaje) {
        return mensajeServicio.guardarMensaje(mensaje);
    }

    @PutMapping("/actualizar/{id}")
    public Optional<Mensaje> actualizarMensaje(@PathVariable Long id,
                                               @RequestBody Mensaje mensaje) {
        Mensaje actualizado = mensajeServicio.actualizarMensaje(id, mensaje);
        return actualizado != null ? Optional.of(actualizado) : Optional.empty();
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminarMensaje(@PathVariable Long id) {
        boolean eliminado = mensajeServicio.eliminarMensaje(id);
        return eliminado ? "Mensaje eliminado correctamente" : "No se pudo eliminar el mensaje";
    }

}
