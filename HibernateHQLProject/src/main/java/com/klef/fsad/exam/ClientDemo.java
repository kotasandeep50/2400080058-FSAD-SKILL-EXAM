package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Invoice i1 = new Invoice(1,"Laptop","2026-03-10","Paid");
        Invoice i2 = new Invoice(2,"Mobile","2026-03-11","Pending");

        session.save(i1);
        session.save(i2);

        tx.commit();

        Query q = session.createQuery("from Invoice");
        List<Invoice> list = q.list();

        for(Invoice i : list)
        {
            System.out.println(i.getId()+" "+i.getName()+" "+i.getDate()+" "+i.getStatus());
        }

        session.close();
        sf.close();
    }
}
