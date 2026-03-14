package com.klu.exp_2;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.criterion.Restrictions;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        StandardServiceRegistry ssr = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml")
                .build();

        Metadata md = new MetadataSources(ssr)
                .getMetadataBuilder()
                .build();

        SessionFactory sf = md.getSessionFactoryBuilder().build();
        Session s = sf.openSession();
        Transaction t;

        // INSERT
        protect p1 = new protect();
        p1.setName("Laptop");
        p1.setDescription("Dell i5");
        p1.setPrice(700000.00);
        p1.setQuantity(10);

        t = s.beginTransaction();
        s.save(p1);
        t.commit();

        System.out.println("Inserted Successfully");

        // UPDATE
        t = s.beginTransaction();
        protect p2 = s.find(protect.class, p1.getId());
        p2.setName("Laptop Updated");
        s.update(p2);
        t.commit();

        System.out.println("Update Successfully");

        // HCQL (Criteria Query)
        Criteria c = s.createCriteria(protect.class);
        c.add(Restrictions.gt("id", 0));
        List<protect> products = c.list();

        System.out.println("HCQL Results:");
        for (protect p : products) {
            System.out.println(p);
        }

        // JPQL
        products = s.createQuery(
                "from protect p where p.id > 0",
                protect.class
        ).getResultList();

        System.out.println("JPQL Results:");
        for (protect p : products) {
            System.out.println(p);
        }

        // Native SQL
        products = s.createNativeQuery(
                "select * from protect where id > 0",
                protect.class
        ).getResultList();

        System.out.println("Native SQL Results:");
        for (protect p : products) {
            System.out.println(p);
        }

        s.close();
        sf.close();
    }
}