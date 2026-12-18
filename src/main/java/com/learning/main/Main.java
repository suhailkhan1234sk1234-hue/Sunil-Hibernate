package com.learning.main;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.learning.entity.Employee;
public class Main {

	public static void main(String[] args) {
		
		Employee e = new Employee(4,"Aasma","male",3000);
		
		Configuration sfg = new Configuration().configure("hibernate.cfg.xml");
		
		 SessionFactory sessionfactory =sfg.buildSessionFactory();
		 
		 Session session = sessionfactory.openSession();
		 
		 Transaction transaction =session.beginTransaction();
		 session.persist(e);
		 transaction.commit();

	}

}
