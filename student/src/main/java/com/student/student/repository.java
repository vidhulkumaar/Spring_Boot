package com.student.student;

import org.springframework.stereotype.Component;
import com.student.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

@Component
public interface Repository extends JpaRepository< Student, Integer>
{

}
