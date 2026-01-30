package com.kodnest.hql;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.*;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	String hql = "from Mentor where mexperience > 5";
    	Query<Mentor> query = session.createQuery(hql, Mentor.class);
    	List<Mentor> mentorsList = query.getResultList();
    	for (Mentor mentor : mentorsList) {
    		System.out.println(mentor);
    	}
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
