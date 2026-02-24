package com.training.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.spring.config.AppConFig;
import com.training.spring.dao.EmployeeDao;
import com.training.spring.entity.Department;
import com.training.spring.entity.Employee;

public class SpringDemo {
	
	public static void main(String[] args) {
//		ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
//		ApplicationContext context = new AnnotationConfigApplicationContext(AppConFig.class);
		
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(AppConFig.class);
		EmployeeDao dao = context.getBean(EmployeeDao.class);
		Employee emp = new Employee("JohnSon",30000);
		Department dept = new Department("Sales");
		emp.setDepartment(dept);
		dao.addEmployee(emp);
		context.close();
//		System.out.println("First name : "+person1.getPersondetails());
//		System.out.println("Person's age "+person1.getAge());
//		
//		Car car = (Car) context.getBean("carId");
//		System.out.println("Car make :" + car.getMake());
//		System.out.println("Car model : " + car.getModel() );
//		System.out.println("Car year of manufracture "+ car.getYear());
		
		
		
	}

}
