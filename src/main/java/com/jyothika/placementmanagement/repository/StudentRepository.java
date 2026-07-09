package com.jyothika.placementmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jyothika.placementmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}