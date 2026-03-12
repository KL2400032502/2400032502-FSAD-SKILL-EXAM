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
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try 
        {
            Transaction tx = session.beginTransaction();

            // I. Insert a new record
            Product p = new Product();
            p.setName("Laptop");
            p.setDescription("Dell Laptop");
            p.setDate(new Date());
            p.setStatus("Available");

            session.save(p);

            tx.commit();
            System.out.println("Product inserted successfully");

            // II. Update Name or Status based on ID
            Transaction tx2 = session.beginTransaction();

            Product product = session.get(Product.class, 1); // ID = 1
            if(product != null)
            {
                product.setName("Updated Laptop");
                product.setStatus("Sold");

                session.update(product);
                System.out.println("Product updated successfully");
            }

            tx2.commit();
        } 
        finally 
        {
            session.close();
            factory.close();
        }
    }
}