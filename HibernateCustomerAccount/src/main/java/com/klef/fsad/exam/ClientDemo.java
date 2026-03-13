package com.klef.fsad.exam;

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

        // INSERT
        CustomerAccount c = new CustomerAccount(
                "Vinuthna",
                "Customer Account",
                "Active",
                new Date()
        );

        session.save(c);

        // UPDATE
        CustomerAccount c2 = session.get(CustomerAccount.class, 1);
        if(c2!=null)
        {
            c2.setStatus("Inactive");
            session.update(c2);
        }

        tx.commit();

        session.close();
        sf.close();

        System.out.println("Insert and Update Successful");
    }
}