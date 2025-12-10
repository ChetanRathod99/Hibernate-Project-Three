package com.main.exmaple.HibernateProjectThrre;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc  = new Scanner(System.in);
    	
    	SessionFactory factory =  new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        
        
        Session session = factory.openSession();
        
        Transaction tx = session.beginTransaction();
        System.out.println("Enter the id to delete");
        
        int id = sc.nextInt();
        
        Student student = session.get(Student.class, id);
        
        if(student != null) {
        	session.remove(student);
        	System.out.println("Student deleted successfully");
        }
        else {
        	System.out.println("Studnet does not exist");
        }
        tx.commit();
        
        session.close();
        factory.close();
    }
}
