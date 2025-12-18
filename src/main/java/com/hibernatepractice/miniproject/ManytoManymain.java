package com.hibernatepractice.miniproject;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Author;
import com.hibernate.entity.Books;


public class ManytoManymain {


		public static void main(String[] args) {
			System.out.println("ptoject started");
			
		  Configuration cfg = new Configuration();
		  cfg.configure("hibernate.cfg.xml");
		  SessionFactory factory=cfg.buildSessionFactory();
		  Session session = factory.openSession();
	      Transaction tx = session.beginTransaction();
	      
	      Books b1 = new Books();
	      Author a1 = new Author();
	      Books b2 = new Books();
	      Author a2 = new Author();
	      Books b3 = new Books();
	      Author a3 = new Author();
	      Books b4 = new Books();
	      Author a4 = new Author();
	      
	      b1.setBid(101);
	      b1.setBname("The Alchemist");
	      b1.setBgenre("Fiction");
	      b1.setBprice(300);
	      
	      b2.setBid(102);
	      b2.setBname("The zahir");
	      b2.setBgenre("spiritual");
	      b2.setBprice(400);
	      
	      b3.setBid(103);
	      b3.setBname("Wings of fire");
	      b3.setBgenre("Biography");
	      b3.setBprice(200);
	      
	      b4.setBid(104);
	      b4.setBname("The Psychology of money");
	      b4.setBgenre("Finance");
	      b4.setBprice(350);
	      
	      a1.setAid(201);
	      a1.setAname("paulo coelho");
	      
	      a2.setAid(202);
	      a2.setAname("A.P.J Abdul Kalam");
	      
	      a3.setAid(203);
	      a3.setAname("Morgan Housel");
	      
	      a4.setAid(204);
	      a4.setAname("Arun Tiwari");
	      
	      //List of books
	      List<Books> bobj= new ArrayList<Books>();
	      bobj.add(b1);
	      bobj.add(b2);
	      
	      List<Books> bobj1= new ArrayList<Books>();
	      bobj1.add(b3);
	      
	      List<Books> bobj2= new ArrayList<Books>();
	      bobj2.add(b4);
	      
	      //List of Authors
	      List<Author> aobj= new ArrayList<Author>();
	      aobj.add(a2);
	      aobj.add(a4);
	      
	      List<Author> aobj1= new ArrayList<Author>();
	      aobj1.add(a1);
	      
	      List<Author> aobj2= new ArrayList<Author>();
	      aobj2.add(a3);
	      
	      
	      b1.setAuthor(aobj1);
	      b2.setAuthor(aobj1);
	      b3.setAuthor(aobj);
	      b4.setAuthor(aobj2);
	      
	      a1.setBooks(bobj);
	      a2.setBooks(bobj1);
	      a3.setBooks(bobj2);
	      a4.setBooks(bobj1);
	      
	      session.save(b1);
	      session.save(b2);
	      session.save(b3);
	      session.save(b4);
	      session.save(a1);
	      session.save(a2);
	      session.save(a3);
	      session.save(a4);

	      tx.commit();
	      
	      session.close();
	      factory.close();
	      
	        
	}

}
