package com.anas.counsellingNew.student.repository;

import com.anas.counsellingNew.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student , Long> {

}
