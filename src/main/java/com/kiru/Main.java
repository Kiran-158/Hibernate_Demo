package com.kiru;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
//        Alien a1 = new Alien();
//
//        a1.setId(11);
//        a1.setName("kiran");
//        a1.setPoints(15);

        SessionFactory factory =new Configuration()
                                 .addAnnotatedClass(Alien.class)
                                 .configure("hibernate.cfg.xml")
                                 .buildSessionFactory();

        Session session = factory.openSession();

//        Transaction transaction = session.beginTransaction();

//        session.persist(a1);

        Alien a1 = session.find(Alien.class,11);
        System.out.println(a1);

//        transaction.commit();

        session.close();
        factory.close();

//        System.out.println("Data inserted successfully.");

    }
}