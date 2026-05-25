package batch_428.Student_application;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transaction;

@Repository
public class SDao {

	@Autowired
	SessionFactory sfn;
	public String Register(student st) {
		
		Session sn=sfn.openSession();
		sn.save(st);
		sn.beginTransaction().commit();
		return "Register Successfully!!";
		
		
	}
	public String login(String username, String password) {
		Session sn=sfn.openSession();
		student st=sn.createQuery("FROM student WHERE username=:username AND password=:password",student.class)
					.setParameter("username", username)
					.setParameter("password", password).uniqueResult();
		sn.close();
		if(st!=null)
		{
			return "Login Successful!!";
		}
		return "User not found. Register first!!";
	}
	public List<student> getAllstudent() {
		Session sn=sfn.openSession();
		List<student> slist=sn.createQuery("FROM student",student.class).list();
		sn.close();
		return slist;
	}
	public String upadteStudent(student st) {
		Session sn=sfn.openSession();
		sn.update(st);
		sn.beginTransaction().commit();
		sn.close();
		return "Updated Successfully!!";
	}
	public String deleteStudent(int id) {
		
		Session sn=sfn.openSession();
		sn.beginTransaction();
		
		student st=sn.get(student.class, id);
		if(st!=null)
		{
			sn.delete(st);
			sn.getTransaction().commit();
			return "Deleted Successfully!!";
			
			
			
		}
		sn.close();
		return "No user with this ID";
		
		
		
	}
	

}
