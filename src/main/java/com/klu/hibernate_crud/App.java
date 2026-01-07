package com.klu.hibernate_crud;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Electronics");
        p.setPrice(50000);
        p.setQuantity(5);
        session.save(p);

        Product prod = session.get(Product.class, p.getId());
        System.out.println("Product Name: " + prod.getName());

        prod.setPrice(48000);
        session.update(prod);

        //session.delete(prod);

        tx.commit();
        session.close();
        factory.close();
    }
}
