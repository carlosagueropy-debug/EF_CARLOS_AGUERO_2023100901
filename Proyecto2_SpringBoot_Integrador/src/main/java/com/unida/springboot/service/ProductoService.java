package com.unida.springboot.service;

import com.unida.springboot.model.Producto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private final List<Producto> lista = new ArrayList<>();

    public ProductoService() {
        lista.add(new Producto(1L, "Teclado", 85000.0));
        lista.add(new Producto(2L, "Mouse", 45000.0));
    }

    public List<Producto> obtenerTodos() {
        return lista;
    }

    public Producto guardar(Producto producto) {
        if (producto.getId() == null) {
            long nuevoId = lista.stream()
                    .mapToLong(Producto::getId)
                    .max().orElse(0L) + 1;
            producto.setId(nuevoId);
        }
        lista.add(producto);
        return producto;
    }
}
