package com.in28minsrestwebservice.restful_web_service.user;
import java.time.LocalDate;
public class User {
	private Integer id;
	private String name;
	private LocalDate birthDate;
	public User(Integer id, String name, LocalDate birthdate) {
		super();
		this.id = id;
		this.name = name;
		this.birthDate = birthdate;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getBirthdate() {
		return birthDate;
	}
	public void setBirthdate(LocalDate birthdate) {
		this.birthDate = birthdate;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", birthdate=" + birthDate + "]";
	}
}
