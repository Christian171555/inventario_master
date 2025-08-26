package com.projectjava.demosclient.dao;

import com.projectjava.demosclient.entity.Productos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductoDao extends JpaRepository<Productos, Long> {

@Query(value = "SELECT * FROM productos WHERE productos.categoria LIKE CONCAT('%', ?1, '%')",
       countQuery = "SELECT count(*) FROM productos WHERE productos.categoria LIKE CONCAT('%', ?1, '%')",
       nativeQuery = true)
Page<Productos> buscarPorCategoria(String palabraClave, Pageable pageable);
}