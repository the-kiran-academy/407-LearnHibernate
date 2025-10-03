package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.Address;
import com.tka.entity.Employee;

public class SaveEmployee {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();

		Address address = new Address("warje", "Haweli", "Pune");
		Employee employee = new Employee("cc", 28, address);

		Transaction tr = session.beginTransaction();
		session.save(employee);
		tr.commit();
	}

}
