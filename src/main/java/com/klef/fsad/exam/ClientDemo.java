package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo
{
    public static void main(String args[])
    {
        ClientDemo demo = new ClientDemo();

        demo.addRestaurant();
        demo.updateRestaurant();
    }

    public void addRestaurant()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction t = session.beginTransaction();

        Restaurant r = new Restaurant();

        r.setId(1);
        r.setName("Tejith's Restaurant");
        r.setStatus(true);
        r.setDate("02/04/2026");

        session.persist(r);

        t.commit();

        System.out.println("Restaurant Added Successfully");

        session.close();
        sf.close();
    }

    public void updateRestaurant()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID to Update: ");
        int rid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name to Update: ");
        String rname = sc.nextLine();

        System.out.print("Enter Status to Update (true/false): ");
        boolean rstatus = sc.nextBoolean();

        Transaction t = session.beginTransaction();

        String hql = "update Restaurant set name = :v1, status = :v2 where id = :v3";

        MutationQuery qry = session.createMutationQuery(hql);

        qry.setParameter("v1", rname);
        qry.setParameter("v2", rstatus);
        qry.setParameter("v3", rid);

        int n = qry.executeUpdate();

        t.commit();

        if(n > 0)
        {
            System.out.println(n + " Restaurant Updated Successfully");
        }
        else
        {
            System.out.println("Restaurant ID Not Found");
        }

        sc.close();
        session.close();
        sf.close();
    }
}