package com.lab.apis.controller;


import com.lab.apis.model.Producto;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;


import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/productos")
public class ProductoController {


    // Lista donde se guardarán nuestros productos
    private List<Producto> productos = new ArrayList<>();


    // Constructor del controlador
    // Aquí agregamos los 5 productos iniciales
    public ProductoController() {


        productos.add(new Producto(
            1,
            "Laptop",
            4500,
            "Tecnologia"
        ));


        productos.add(new Producto(
            2,
            "Mouse",
            150,
            "Tecnologia"
        ));


        productos.add(new Producto(
            3,
            "Teclado",
            300,
            "Tecnologia"
        ));


        productos.add(new Producto(
            4,
            "Escritorio",
            1200,
            "Muebles"
        ));


        productos.add(new Producto(
            5,
            "Silla",
            850,
            "Muebles"
        ));
    }


    // GET /api/productos
    // Devuelve todos los productos
    @GetMapping
    public List<Producto> obtenerProductos() {
        return productos;
    }


    // GET /api/productos/{id}
    // Devuelve un producto específico según su id
    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable int id) {


        for (Producto producto : productos) {


            if (producto.getId() == id) {
                return producto;
            }
        }


        return null;
    }
    // POST /api/productos
// Agrega un nuevo producto
@PostMapping
public Producto agregarProducto(@RequestBody Producto producto) {


    productos.add(producto);


    return producto;
}
// PUT /api/productos/{id}
// Actualiza completamente un producto existente
@PutMapping("/{id}")
public Producto actualizarProducto(
        @PathVariable int id,
        @RequestBody Producto productoActualizado) {


    for (Producto producto : productos) {


        if (producto.getId() == id) {


            producto.setNombre(productoActualizado.getNombre());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setCategoria(productoActualizado.getCategoria());


            return producto;
        }
    }


    return null;
}
// PATCH /api/productos/{id}
// Actualiza solamente los campos enviados
@PatchMapping("/{id}")
public Producto actualizarProductoParcial(
        @PathVariable int id,
        @RequestBody Map<String, Object> cambios) {

    for (Producto producto : productos) {

        if (producto.getId() == id) {

            if (cambios.containsKey("nombre")) {
                producto.setNombre((String) cambios.get("nombre"));
            }

            if (cambios.containsKey("precio")) {
                producto.setPrecio(
                    ((Number) cambios.get("precio")).doubleValue()
                );
            }

            if (cambios.containsKey("categoria")) {
                producto.setCategoria((String) cambios.get("categoria"));
            }

            return producto;
        }
    }

    return null;
}
// DELETE /api/productos/{id}
// Elimina un producto según su id
@DeleteMapping("/{id}")
public Producto eliminarProducto(@PathVariable int id) {

    for (Producto producto : productos) {

        if (producto.getId() == id) {
            productos.remove(producto);
            return producto;
        }
    }

    return null;
}
}
//Iniciar la pagina: .\mvnw.cmd spring-boot:run

