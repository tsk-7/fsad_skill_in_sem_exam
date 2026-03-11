package com.fsad.klef.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT OPERATION
        Suppliers s = new Suppliers();
        s.setName("ABC Suppliers");
        s.setDescription("Electronics Supplier");
        s.setDate(new Date());
        s.setStatus("Active");
        s.setEmail("abc@gmail.com");
        s.setContact("9876543210");

        session.save(s);

        System.out.println("Supplier Inserted Successfully");

        tx.commit();


        // UPDATE OPERATION
        Transaction tx2 = session.beginTransaction();

        Suppliers sup = session.get(Suppliers.class, 1);

        if(sup != null)
        {
            sup.setName("XYZ Suppliers");
            sup.setStatus("Inactive");

            session.update(sup);

            System.out.println("Supplier Updated Successfully");
        }
        else
        {
            System.out.println("Supplier Not Found");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}