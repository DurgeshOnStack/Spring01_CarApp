package com.nit.main;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.nit.sbeans.Car;

public class CarMain {
	public static void main(String []args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/ApplicationContext.xml");	
		 Car c1=(Car) ctx.getBean("c");
		System.out.println(c1.toString());
	}

}
