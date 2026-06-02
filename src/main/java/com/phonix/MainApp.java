package com.phonix;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class MainApp {
	
	public static void main(String[] args)
	{
		Session session=new Configuration().configure("config.xml").buildSessionFactory().openSession();
		Transaction tr=session.beginTransaction();
		
		Employee e1=new Admin(1,"X",12345,432);
		Employee e2=new HumanResource(2,"Y",53342,123);
		Employee e3=new SalesPerson(3,"Z",3242,34);
		
		session.persist(e1);
		session.persist(e2);
		session.persist(e3);
		
		tr.commit();
		session.close();
		
		
		
		
	}

}
