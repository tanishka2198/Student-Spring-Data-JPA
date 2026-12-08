package com.cts;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cts.entity.Student;
import com.cts.repo.StudentRepository;

@SpringBootApplication
public class StudentSpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(StudentSpringDataJpaApplication.class, args);

		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);

		StudentRepository repo = context.getBean(StudentRepository.class);

		s1.setRollNo(101);
		s1.setName("Navin");
		s1.setMarks(75);

		s2.setRollNo(102);
		s2.setName("Kiran");
		s2.setMarks(80);

		s3.setRollNo(103);
		s3.setName("Harsh");
		s3.setMarks(70);

		repo.save(s1);
		repo.save(s2);
		repo.save(s3);

		//find all students
		System.out.println(repo.findAll());
		
		/*
		 * The findById() method fetches a single record from the database based on its primary key. 
		 * It returns an Optional object that provides a flexible way of handling cases 
		 * where a record may or may not exist in the database. 
		 * 		● If the record is found, the Optional contains the entity. 
		 * 		● If the record is not found, the Optional is empty, 
		 * 			preventing NullPointerException by offering safe ways to handle absent values. 
		 * 
		 * Using methods like orElse(), we can safely handle the absence of data without null checks. 
		 */
//		Optional<Student> student = repo.findById(103); 
//		System.out.println(student.orElse(new Student())); 
		//using java8 functional programming:
		Student s = repo.findById(103).orElse(new Student());
		System.out.println(s);
		
		//findByName
		System.out.println(repo.findByName("Navin"));
		System.out.println(repo.findByMarks(80));
		System.out.println(repo.findByMarksGreaterThan(70));
	}

}
