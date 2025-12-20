package com.spring.jpa;

import java.util.HashSet;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.context.annotation.Bean;

/**
 * Main entry point for the Spring Boot JPA application.
 *
 * Responsibilities:
 * 1. Bootstraps the Spring context
 * 2. Demonstrates a simple algorithm example
 * 3. (Commented) Shows how to execute JPA logic after beans load
 */
@SpringBootApplication
public class JpaApplication {

	/**
	 * Application starting point.
	 *
	 * @param args command-line arguments
	 */

	public static void main(String[] args) {

		// Starts Spring Boot and initializes all Spring beans
		SpringApplication.run(JpaApplication.class, args);

	}

	/*
	 * ============================================================
	 * SPRING BOOT + JPA EXECUTION AFTER CONTEXT INITIALIZATION
	 * ============================================================
	 *
	 * CommandLineRunner executes AFTER:
	 * - Spring Context is fully loaded
	 * - All beans are created
	 * - Dependency Injection is complete
	 *
	 * This is the recommended place for:
	 * - Initial data loading
	 * - Database testing
	 * - Startup logic
	 */

	// @Bean
	// public CommandLineRunner commandLineRunner(StudentDao studentDao) {
	//
	// return runner -> {
	//
	// System.out.println("Spring Boot started successfully!");
	//
	// // Uncomment the desired operation
	// // createStudent(studentDao);
	// // queryStudents(studentDao);
	// // updateStudent(studentDao);
	// };
	// }

	/*
	 * ============================================================
	 * CREATE STUDENT
	 * ============================================================
	 *
	 * Demonstrates how to persist a new entity into the database.
	 */

	// private void createStudent(StudentDao studentDao) {
	//
	// // Create a new Student entity
	// Student tempStudent =
	// new Student("John", "Doe", "john@gmail.com");
	//
	// // Save entity using DAO
	// studentDao.save(tempStudent);
	//
	// System.out.println("Saved student: " + tempStudent);
	// }

	/*
	 * ============================================================
	 * QUERY STUDENTS
	 * ============================================================
	 *
	 * Demonstrates retrieving data from the database.
	 */

	// private void queryStudents(StudentDao studentDao) {
	//
	// // Fetch all students
	// List<Student> students = studentDao.findAll();
	//
	// for (Student stud : students) {
	// System.out.println(stud);
	// }
	//
	// // Fetch students by name
	// // List<Student> studentsByName =
	// // studentDao.findByName("MorningStar");
	// }

	/*
	 * ============================================================
	 * UPDATE STUDENT
	 * ============================================================
	 *
	 * Demonstrates updating an existing database record.
	 */

	// private void updateStudent(StudentDao studentDao) {
	//
	// int id = 1;
	//
	// // Retrieve existing student
	// Student existStudent = studentDao.findById(id);
	//
	// // Update fields
	// existStudent.setFirstName("Scott");
	// existStudent.setLastName("Macall");
	// existStudent.setEmail("scott@gmail.com");
	//
	// // Persist changes
	// studentDao.update(existStudent);
	//
	// System.out.println("Updated student: " + existStudent);
	// }
}
