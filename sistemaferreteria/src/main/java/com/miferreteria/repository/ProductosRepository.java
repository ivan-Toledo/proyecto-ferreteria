package com.miferreteria.repository;
import com.miferreteria.model.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ProductosRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional  
    public void save(Producto pro){
        entityManager.persist(pro);
    }
    
    public Producto searchbyid(Long id){
        return entityManager.find(Producto.class, id);
    } 

    @Transactional
    public Producto actulizar(Producto pro){
        return entityManager.merge(pro);
    }
    @Transactional
    public void delete(Long id){
        Producto pro = searchbyid(id);
        if(pro != null){
            entityManager.remove(pro);
        }
    }

    public List<Producto> findAll(){
        return entityManager.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
    }

    public Long count(){
        return entityManager.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).getSingleResult();
    }
}
