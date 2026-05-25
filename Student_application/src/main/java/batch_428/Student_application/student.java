package batch_428.Student_application;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class student {
	
	@Id
	int id;
	String name;
	String course;
	String city;
	float percentage;
	String username;
	String password;
	
	public student() {
		
	}

	public student(int id, String name, String course, String city, float percentage, String username,
			String password) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
		this.city = city;
		this.percentage = percentage;
		this.username = username;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "student [id=" + id + ", name=" + name + ", course=" + course + ", city=" + city + ", percentage="
				+ percentage + ", username=" + username + ", password=" + password + "]";
	}

	
	
	
	

}
