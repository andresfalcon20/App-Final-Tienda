package com.example.App_tienda.servicio;

import com.example.App_tienda.entidad.Mensaje;
import com.example.App_tienda.entidad.Cliente;
import com.example.App_tienda.repositorio.MensajeRepositorio;
import com.example.App_tienda.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class MensajeServicio {

    @Autowired
    private MensajeRepositorio mensajeRepositorio;

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Transactional(readOnly = true)
    public List<Mensaje> mostrarMensajes() {
        return mensajeRepositorio.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Mensaje> buscarMensajePorId(Long id) {
        return mensajeRepositorio.findById(id);
    }

    @Transactional
    public Mensaje guardarMensaje(Mensaje mensaje) {

        Cliente cliente = mensaje.getCliente();
        if (cliente != null && cliente.getId() == null) {
            cliente = clienteRepositorio.save(cliente);
            mensaje.setCliente(cliente);
        }


        return mensajeRepositorio.save(mensaje);
    }

    @Transactional
    public Mensaje actualizarMensaje(Long id, Mensaje mensajeActualizado) {
        Optional<Mensaje> optionalMensaje = mensajeRepositorio.findById(id);
        if (optionalMensaje.isPresent()) {
            Mensaje mensajeExistente = optionalMensaje.get();

            if (mensajeExistente.getCliente() != null && mensajeActualizado.getCliente() != null) {
                Cliente clienteActualizado = mensajeActualizado.getCliente();
                clienteActualizado.setId(mensajeExistente.getCliente().getId());
                clienteRepositorio.save(clienteActualizado);
                mensajeExistente.setCliente(clienteActualizado);
            }

            if (mensajeActualizado.getProducto() != null) {
                mensajeExistente.setProducto(mensajeActualizado.getProducto());
            }
            mensajeExistente.setContenido(mensajeActualizado.getContenido());

            return mensajeRepositorio.save(mensajeExistente);
        } else {
            return null;
        }
    }


    public boolean eliminarMensaje(Long id) {
        if (mensajeRepositorio.existsById(id)) {
            mensajeRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
}