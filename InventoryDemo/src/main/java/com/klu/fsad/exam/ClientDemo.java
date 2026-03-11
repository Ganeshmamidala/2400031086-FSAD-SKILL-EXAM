package com.klu.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Inventory inv = new Inventory(
                "sai",
                "Student",
                new Date(),
                "pass"
        );

        session.save(inv);

        tx.commit();
        System.out.println("Inserted Successfully");

        // DELETE RECORD
        session.beginTransaction();

        Inventory obj = session.get(Inventory.class,1);

        if(obj!=null)
        {
            session.delete(obj);
            System.out.println("Deleted Successfully");
        }
        
        

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}