package com.coders.first;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
//    	System.out.println("iam singolton");
//    	System.out.println("prototype");
        // Load the Spring configuration XML from classpath
        ApplicationContext context = new ClassPathXmlApplicationContext("myclass/std.xml");
        
        Collection col=(Collection)context.getBean("collection");
        System.out.println(col);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        

        System.out.println("XML file loaded successfully!");
        

//       Person p= (Person)context.getBean("person");
//       Person p1= (Person)context.getBean("person");
//       System.out.println(p);
//       System.out.println(p1);
        
//        Student std=(Student)context.getBean("student");
//        System.out.println(std);
        
//        std.setId(101);
//        std.setName("rekha");
//        std.setAge(20);
//        std.setCollege("svcv");
//        System.out.println(std);
//        Student std2=(Student)context.getBean("student");
//        System.out.println(std2);
//        Student std3=(Student)context.getBean("student");
//        System.out.println(std3);
//        Student std4=(Student)context.getBean("student");
//        System.out.println(std4);
//        
          
//        Student std1=context.getBean("student",Student.class);
        
//          Student std3=context.getBean(Student.class); 
        
//        Student std4= (Student) context.getBean(101,"rekha",30,"vemu");
          
          
          
//        System.out.println(context.getBean("student",Student.class));
    }
}
