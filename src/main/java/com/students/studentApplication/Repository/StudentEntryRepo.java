package com.students.studentApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.students.studentApplication.Entity.StudentEntry;

@Repository
public interface StudentEntryRepo extends JpaRepository<StudentEntry, Long>{

}
