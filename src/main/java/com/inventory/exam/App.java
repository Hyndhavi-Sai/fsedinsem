package com.inventory.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class App {

 public static void main(String[] args) {

  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Transport t = new Transport();
  t.setId(1);
  t.setName("Bus");
  t.setDate("12-03-2026");
  t.setStatus("Active");

  session.save(t);

  tx.commit();

  Query q = session.createQuery("from Transport");

  List<Transport> list = q.list();

  for(Transport tr : list)
  {
   System.out.println(tr.getId()+" "+tr.getName()+" "+tr.getDate()+" "+tr.getStatus());
  }

  session.close();
  sf.close();
 }
}