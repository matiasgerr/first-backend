package com.argentina.dev.back_demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.argentina.dev.back_demo.Entities.Producto;
import com.argentina.dev.back_demo.Repositories.ProductoRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired 
    private ProductoRepository productoRepository;

    @GetMapping
    public List<Producto> getAllProductos(){
      return   productoRepository.findAll();
    }

    @GetMapping("/{id}")
        public Producto getProductoById(@PathVariable int id){
            return productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("no se encontro el producto con el id: " + id));

        };
    
    
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable int id, @RequestBody Producto detallesProducto){
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("no se encontro el producto con el id: " + id));

        producto.setNombre(detallesProducto.getNombre());
        producto.setPrecio(detallesProducto.getPrecio());
        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public String deleteProducto(@PathVariable int id){
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("no se encontro el producto con el id: " + id));
        //2. pero si queremos solamente devolver el producto eliminado, este deberia quedar como ultimo en vez del return del string.
        productoRepository.delete(producto);

        //1. esta seria la version con la cual devuelve un string.
        return "El producto con el id: " + id + " ha sido eliminado correctamente";

    }
}
