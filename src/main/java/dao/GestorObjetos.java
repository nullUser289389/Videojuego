package dao;

import jakarta.persistence.*;
import modelo.Objeto;
import util.JPAUtil;

import java.util.List;

public class GestorObjetos {
//===================================================================================================================================================================================================================
    public boolean registrarObjetos(List<Objeto> objetos){
        boolean correcto = false;
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            try {
                // … un persist() por cada objeto de la lista
                for(Objeto objeto : objetos){
                    em.persist(objeto);
                }
                tx.commit();
                correcto = true;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback(); // no se guarda ningún objeto de la lista
                }
                System.out.println("Error al registrar los objetos, se deshacen los cambios: "
                        + e.getMessage());
            }
        } catch (PersistenceException e) {
            System.out.println("Error de acceso a la base de datos: " + e.getMessage());
        }
        return correcto;
    }

    //===================================================================================================================================================================================================================

    public Objeto buscarObjetoPorNombre(String nombre){
        Objeto objeto = null;
        try(EntityManager em = JPAUtil.getEntityManager()){
            objeto = em
                    .createQuery("SELECT obj FROM Objeto obj WHERE obj.nombre = ?1", Objeto.class)
                    .setParameter(1, nombre).getSingleResult();
        } catch (PersistenceException e) {
            System.out.println(e.getMessage());
        }
        return objeto;
    }

}
