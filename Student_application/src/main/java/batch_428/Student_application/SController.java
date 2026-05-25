package batch_428.Student_application;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SController {
	
	@Autowired
	SService s;
	
	@PostMapping("/Register")
	public String Register(@RequestBody student st)
	{
		return s.Register(st);
	}
	
	@GetMapping("/Login/{username}/{password}")
	public String login(@PathVariable String username,@PathVariable String password)
	{
		return s.login(username,password);
	}
	
	@GetMapping("/getAllStudent")
	public List<student> getAllstudent()
	{
		return s.getAllstudent();
	}
	
	@GetMapping("/getAllStudenrByID/{id}")
	public student getAllStudentById(@PathVariable int id)
	{
		return s.getAllStudentById(id);
	}
	
	@GetMapping("/getstudentByname/{name}")
	public student getStudentByname(@PathVariable String name)
	{
		return s.getStudentByname(name);
	}
	
	@PutMapping("/updateStudent")
	public String upadteStudent(@RequestBody student st)
	{
		return s.upadteStudent(st);
	}
	
	@DeleteMapping("/Deletestudent/{id}")
	public String deleteStudent(@PathVariable int id)
	{
		return s.deleteStudent(id);
	}
	
	@GetMapping("/getTopperstudent")
	public List<student> gettopper()
	{
		return s.gettopper();
	}
	
	@GetMapping("/getSecondTopper")
	public List<student>getsecondtopper()
	{
		return s.getsecondtopper();
	}

}
