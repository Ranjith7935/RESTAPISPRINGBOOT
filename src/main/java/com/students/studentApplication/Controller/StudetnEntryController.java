package com.students.studentApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.students.studentApplication.Entity.StudentEntry;
import com.students.studentApplication.Repository.StudentEntryRepo;

@RestController
@RequestMapping("/student")
public class StudetnEntryController {
	@Autowired
	private StudentEntryRepo studentEntryRepo;
	@GetMapping //get
	public List<StudentEntry> getAll(){
		return studentEntryRepo.findAll();
		
	}
	@PostMapping//post
	public StudentEntry create(@RequestBody StudentEntry entry) {
		return studentEntryRepo.save(entry);
	}
	@PutMapping("sid/{id}")//put
	public StudentEntry update(@PathVariable Long id,@RequestBody StudentEntry entry ) {
		entry.setSid(id);
		return studentEntryRepo.save(entry);
	}
	@DeleteMapping("sid/{id}")
	public void deleteById(@PathVariable Long id) {
		studentEntryRepo.deleteById(id);
	}
	
	
	

}
