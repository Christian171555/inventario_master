package com.projectjava.demosclient.dao;

import com.projectjava.demosclient.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClienteDao extends JpaRepository<Cliente, Long> {

    // 🔎 Búsqueda por nombre o tipo de factura usando LIKE
    @Query("SELECT c FROM Cliente c WHERE c.nombre LIKE %?1% OR c.tipofactura LIKE %?1%")
    Page<Cliente> buscarPorPalabraClave(String palabraClave, Pageable pageable);
}