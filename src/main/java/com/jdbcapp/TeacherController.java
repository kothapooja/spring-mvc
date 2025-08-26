package com.jdbcapp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class TeacherController {

	@Autowired 
	private TeacherDao dao; 
	@RequestMapping(value = { "/", "/index" }) 
	public String home(Model model) { 
	List<Teacher> list = dao.getListOfTeacher(); 
	model.addAttribute("list", list); 
	return "index"; 
	} 
	@RequestMapping("/teacherform") 
	public String showForm(Model model) { 
	model.addAttribute("teacher", new Teacher()); 
	return "add_teacher"; // WEB-INF/views/add-teacher.jsp 
	} 
	/* 
	* This method will save an teacher object into table. 
	*/ 
	@RequestMapping(value = "/add", method = RequestMethod.POST) 
	public String addTeacher(@ModelAttribute("teacher")Teacher t) { 
	dao.insert(t); 
	return "redirect:/index"; // WEB-INF/views/add-teacher.jsp 
	} 
	/* 
	* This method will show the Edit teacher Page to user 
	*/ 
	@RequestMapping(value = "editteacherform/{id}") 
	public String showEditForm(@PathVariable("id") Integer id, Model 
	model) { 
		Teacher teacher = dao.getTeacherById(id); 
	model.addAttribute("teacher", teacher); 
	return "update_teacher"; // WEB-INF/views/update-teacher.jsp 
	} 
	/* 
	* This method will update teacher's information 
	*/ 
	@RequestMapping(value = "editteacherform/update", method = 
	RequestMethod.POST) 
	public String updateTeacher(@ModelAttribute("teacher") Teacher t) { 
	dao.update(t); 
	return "redirect:/index"; // WEB-INF/views/index.jsp 
	} 
	@RequestMapping(value = "deleteteacher/{id}") 
	public String deleteTeacher(@PathVariable("id") Integer id, Model 
	model) { 
	dao.delete(id); 
	return "redirect:/index"; // WEB-INF/views/index.jsp 
	} 
	
	
}
