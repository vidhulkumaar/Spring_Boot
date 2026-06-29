package com.student.student;

import com.student.student.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Services {
    @Autowired
    private Repository r;

    public Student createStudent(Student st) {
        return r.save(st);
    }

    public List<Student> getAll() {
        return r.findAll();
    }
    public Student updatedetails(Student st) {
        return r.save(st);
    }

    public String deletestud(int id) {
        r.deleteById(id);
        return "Successfull";
    }


    public Page<Student> page(int page, int size) {
        Pageable pg = PageRequest.of(page,size);
        return r.findAll(pg);
    }
}
