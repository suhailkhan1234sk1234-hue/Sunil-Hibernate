package com.learning.main;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Employee;
public class Main {

	public static void main(String[] args) {
		
		//Employee e = new Employee("Nihal","male",3000);
		
		Employee e = new Employee();
		
		 SessionFactory sessionfactory = HibernateConfiguration.getSessionFactory();
		 
		 Session session = sessionfactory.openSession();
		 
		 Transaction transaction =session.beginTransaction();
		 //session.persist(e);
		// transaction.commit();
//		  Employee employee = session.find(Employee.class,2);
//		 System.out.println(employee);
		 
		 session.load(e, 1);
		 System.out.println(e);
		 session.close();

	}

}
