package com.student.student;

import com.student.student.entity.Student;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class Controller {
    @Autowired
    private Services s;
    @PostMapping("/create")
    ResponseEntity create(@Valid @RequestBody Student st)
    {
        return new ResponseEntity(s.createStudent(st), HttpStatus.CREATED);
    }
    @GetMapping("/all")
    public List<Student> all()
    {
        return s.getAll();
    }
    @PutMapping("/update")
    public Student update(@RequestBody Student st)
    {
        return s.updatedetails(st);
    }
    @DeleteMapping("/del/{id}")
    public String delete(@PathVariable int id)
    {
        return s.deletestud(id);
    }
    @GetMapping("/page")
    public Page<Student> getall(@RequestParam int page,@RequestParam int size)
    {
        return s.page(page,size);
    }

}
