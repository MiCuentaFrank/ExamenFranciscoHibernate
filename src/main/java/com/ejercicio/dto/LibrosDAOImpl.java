package com.ejercicio.dto;

import com.ejercicio.model.Libro;
import com.ejercicio.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class LibrosDAOImpl implements LibroDAO{

    @Override
    public void insertarAll(List<Libro> libros) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx=session.beginTransaction();
            for (Libro l: libros) {
                session.persist(l);
            }
            tx.commit();
        }catch (Exception e){
            if(tx!=null) tx.rollback();
            e.printStackTrace();
        }

    }

    @Override
    public List<Libro> findByGenero(String genero) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Libro WHERE genero = :genero", Libro.class)
                    .setParameter("genero", genero)
                    .list();
        }

    }

    @Override
    public List<Libro> findByYearRange(Integer yearMin, Integer yearMax) {

        try(Session session = HibernateUtil.getSessionFactory().openSession()){;
            return session.createQuery("FROM Libro WHERE anio_publicacion BETWEEN :yearMin AND :yearMax", Libro.class)
                    .setParameter("yearMin", yearMin)
                    .setParameter("yearMax", yearMax)
                    .list();
        }
    }

    @Override
    public List<Libro> findAvailable() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("FROM Libro WHERE disponible = true", Libro.class)
                    .list();
        }

    }
}
