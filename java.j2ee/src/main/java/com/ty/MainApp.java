package com.ty;
 

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class MainApp {
       
	public static void main(String args) {
		
		//1.
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("vikas");
		//2.
		EntityManager em=emf.createEntityManager();
		
		//3.
		EntityTransaction et=em.getTransaction();
		//4
		Student s=new Student();
		
		s.setRoll(123);
		s.setName("Jegan");
		s.setAge(22);
		
		
	    et.begin();
	    em.persist(s);
	    et.commit();
	    System.out.println("data inserted");
	}
}
