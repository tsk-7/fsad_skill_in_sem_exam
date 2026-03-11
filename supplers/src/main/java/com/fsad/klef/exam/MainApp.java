package com.fsad.klef.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        session.beginTransaction();

        Suppliers s = new Suppliers();
        s.setId(1);
        s.setName("ABC Suppliers");
        

        session.save(s);

        session.getTransaction().commit();

        session.close();
        factory.close();

        System.out.println("Data inserted successfully!");
    }
}