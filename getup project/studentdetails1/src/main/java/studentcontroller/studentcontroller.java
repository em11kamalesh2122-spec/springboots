package studentcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmodel.studentmodel;

@RestController
	@RequestMapping("/students")
	public class studentcontroller { 
	    List<studentmodel> students = new ArrayList<>();
	    @PostMapping
	    public String addStudent(@RequestBody studentmodel student) {
	        students.add(student);
	        return "Student detail inserted successfully!!";
	    } 
	    @GetMapping
	    public List<studentmodel> getAllStudents() {
	        return students;
	    }
	    @GetMapping("/{id}")
	    public studentmodel getStudentById(@PathVariable int id) {
	        for (studentmodel s : students) {
	            if (s.getId() == id) {
	                return s;
	            }
	        }
	        return null;
	    }
	    @PutMapping("/{id}")
	    public studentmodel updateStudent(@PathVariable int id, @RequestBody studentmodel student) {
	        for (studentmodel s : students) {
	            if (s.getId() == id) {
	                s.setName(student.getName());
	                s.setAge(student.getAge());
	                s.setDepartment(student.getDepartment());
	                s.setCourse(student.getCourse());
	                s.setCity(student.getCity());
	                return "Student detail updated successfully!!;
	            }
	        }
	        return null;
	    }

	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable int id) {
	    	for (studentmodel s : students) {
	    		if (s.getId()==id) {
	    			students.remove(s);
	        return "Student deleted successfully" ;
	    }
	    
}
	
return "Student not found";
}

}


