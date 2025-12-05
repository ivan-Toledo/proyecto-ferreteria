package com.miferreteria.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import com.miferreteria.service.ProductoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.miferreteria.model.Producto;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
    
@RestController
@RequestMapping("/api/productos")

public class ProductoController {
    @Autowired
    private ProductoService proser;

    @PostMapping
    public String crearProducto(@RequestBody Producto pro){
        proser.creaProducto(pro);
        return "Producto creado exitosamente";
    }
    
    @GetMapping
    public List<Producto> listar(){
        return proser.listarTodos();
    }

    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id){
        proser.eliminar(id);
        return "Producto eliminado exitosamente";
    }

    @GetMapping("/{id}")
    public Producto buscar(@PathVariable Long id){
        return proser.buscarPorId(id);
    }
}
