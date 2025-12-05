package com.miferreteria.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.miferreteria.model.Producto;
import com.miferreteria.repository.ProductosRepository;
import java.util.List;
import com.miferreteria.exeption.ValidacionException;
import com.miferreteria.exeption.RecursoNoEncontradoException;
@Service
public class ProductoService {
    @Autowired
    private ProductosRepository repopro;

    public void creaProducto(Producto pro){
        if(pro.getPrecio().signum() == -1){
            throw new ValidacionException("El precio no puede ser negativo");
        }
        if(pro.getStock() < 0){
            throw new ValidacionException("El stock no puede ser negativo");
        }
        if(pro.getNombre()==null || pro.getNombre().isBlank()){
            throw new ValidacionException("El nombre del producto es obligatorio");
        }
        if(pro.getDescripcion() == null){
            throw new ValidacionException("La descripcion del producto es obligatoria");
        }
        if(pro.getDescripcion().isBlank()){
            throw new ValidacionException("La descripcion del producto no puede estar vacia");
        }
        repopro.save(pro);
    }

    public List<Producto> listarTodos(){
        return repopro.findAll();
    }
    
    public Producto buscarPorId(Long id){
        if(repopro.searchbyid(id)==null){
            throw new RecursoNoEncontradoException("El producto con id "+id+" no fue encontrado");
        }
        return repopro.searchbyid(id);
    }

    public String eliminar(Long id){
        if(repopro.searchbyid(id)==null){
            throw new RecursoNoEncontradoException("El producto con id "+id+" no fue encontrado");
        }
        repopro.delete(id);
        return "Producto eliminado exitosamente";
    }
    public Producto actualizar(Long id, Producto pro){
        if(repopro.searchbyid(id)==null){
            throw new RecursoNoEncontradoException("El producto con id "+id+" no fue encontrado");
        }
        Producto productoactual = repopro.searchbyid(id);
        if(pro.getNombre() != null && productoactual.getNombre() != pro.getNombre()){
            productoactual.setNombre(pro.getNombre());
        }
        if(pro.getDescripcion() != null && productoactual.getDescripcion() != pro.getDescripcion()){
            productoactual.setDescripcion(pro.getDescripcion());
        }
        if(pro.getPrecio() !=null && pro.getPrecio().signum() != -1 && productoactual.getPrecio() != pro.getPrecio()){
            productoactual.setPrecio(pro.getPrecio());
        }
        if(pro.getStock() != null && pro.getStock() >=0 && productoactual.getStock() != pro.getStock()){
            productoactual.setStock(pro.getStock());
        }
        repopro.save(productoactual);
        return productoactual;
    }
}
