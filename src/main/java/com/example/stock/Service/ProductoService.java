package com.example.stock.Service;

import com.example.stock.Model.Producto;
import com.example.stock.Repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    public final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

    public void save(Producto producto) {
        productoRepository.save(producto);
    }


    public Producto findById(Long id){
        return productoRepository.findById(id).orElse(null);
    }

    public void delete (Long id){
        productoRepository.deleteById(id);
    }
}
