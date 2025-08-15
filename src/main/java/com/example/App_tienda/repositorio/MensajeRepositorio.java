package com.example.App_tienda.repositorio;

import com.example.App_tienda.entidad.Cliente;
import com.example.App_tienda.entidad.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensajeRepositorio extends JpaRepository<Mensaje, Long> {
}
