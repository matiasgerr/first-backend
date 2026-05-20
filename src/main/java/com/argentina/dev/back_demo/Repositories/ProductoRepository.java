package com.argentina.dev.back_demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.argentina.dev.back_demo.Entities.Producto;

public interface ProductoRepository  extends JpaRepository<Producto, Integer>{
                
}
