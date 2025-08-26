package com.jdbcapp;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class TeacherDao {

	
	private JdbcTemplate jdbcTemplate; 
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) { 
	this.jdbcTemplate = jdbcTemplate; 
	 } 
	 public int insert(Teacher teacher) { 
	  String sql = "insert into Teacher (name,email,subject,city,country)"+
	     "values ('" + teacher.getName() 
	    + "','" + teacher.getEmail() + "','" + 
	    teacher.getSubject() + "','" + teacher.getCity() + "','" 
	    + teacher.getCountry() + "') "; 
	  return jdbcTemplate.update(sql); 
	 } 
	 public int update(Teacher teacher) { 
	  String sql = "update Teacher set name = '" + teacher.getName() 
	+ "', email = '" + teacher.getEmail() 
	    + "', subject = '" + teacher.getSubject() + 
	"', city = '" + teacher.getCity() + "', country='" 
	    + teacher.getCountry() + "' where id = '" + 
	    teacher.getId() + "' "; 
	  return jdbcTemplate.update(sql); 
	 } 
	 public int delete(int id) { 
	  String sql = "delete from Teacher where id = '" + id + "'"; 
	  return jdbcTemplate.update(sql); 
	 } 
	 public Teacher getTeacherById(int id) { 
	  String sql = "select * from Teacher where id = '" + id + "'"; 
	  return jdbcTemplate.queryForObject(sql, new 
	RowMapperImpl()); 
	 } 
	 public List<Teacher> getListOfTeacher() { 
	  String sql = "select * from Teacher"; 
	  return jdbcTemplate.query(sql, new RowMapperImpl()); 
	 }
}
