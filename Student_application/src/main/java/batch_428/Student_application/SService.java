package batch_428.Student_application;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SService {

	@Autowired
	SDao d;

	public String Register(student st) {
		
		return d.Register(st);
	}

	public String login(String username, String password) {
		return d.login(username,password);
	}

	public List<student> getAllstudent() {
	return d.getAllstudent();
	}

	public student getAllStudentById(int id) {
		List<student>st=d.getAllstudent();
		for(student s:st)
		{
			if(s.getId()==id)
			{
				return s;
			}
		}
		return null;
		
	}

	public student getStudentByname(String name) {
		List<student>slist=d.getAllstudent();
		for(student s:slist)
		{
			if(s.getName().equals(name))
			{
				return s;
			}
		}
		return null;
	}

	public String upadteStudent(student st) {
		return d.upadteStudent(st);
	}

	public String deleteStudent(int id) {
		return d.deleteStudent(id);
	}

	public List<student> gettopper() {
		List<student>slist=d.getAllstudent();
		return
		slist.stream().sorted((b1,b2)->Float.compare(b2.getPercentage(), b1.getPercentage()))
		.limit(1).toList();
		
		
	}

	public List<student> getsecondtopper() {
		List<student>slist=d.getAllstudent().stream()
				.sorted((b1,b2)->Float.compare(b2.getPercentage(), b1.getPercentage()))
				.limit(3).toList();
		List<student>secondtop=new ArrayList<>();
		
		secondtop.add(slist.get(1));
		return secondtop;
		
		
		
		
	}

	

	

	

	
}
