package com.ejercicio.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        }catch (Exception e){
            System.err.println("Error en la creacion de la session factory");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }

    }
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    public static void cerrar(){
        sessionFactory.close();
    }
}
