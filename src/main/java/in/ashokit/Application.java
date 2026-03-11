package in.ashokit;

import in.ashokit.entity.Student;
import in.ashokit.repository.StudentRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;


@SpringBootApplication
public class Application {

    private final StudentRepository studentRepository;


    Application(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
	
	
	public static void main(String[] args) {
		
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
         StudentRepository studentRepo = context.getBean(StudentRepository.class);
         
       Student s = new Student(100, "Mike", 500l, "Male", "Y");
        studentRepo.save(s);
        System.out.println("Record is saved");
       
    		   
         
       
	}

}
