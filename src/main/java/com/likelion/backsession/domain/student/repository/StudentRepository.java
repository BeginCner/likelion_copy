package com.likelion.backsession.domain.student.repository;

import com.likelion.backsession.domain.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}