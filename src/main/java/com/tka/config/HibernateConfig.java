package com.tka.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.Address;
import com.tka.entity.Employee;

public class HibernateConfig {
	
	public static SessionFactory getSessionFactory(){
		
		Configuration configuration=new Configuration();
		configuration.configure();
		configuration.addAnnotatedClass(Address.class);
		configuration.addAnnotatedClass(Employee.class);
		
		SessionFactory sf = configuration.buildSessionFactory();
		
		return sf;
		
	}

}
