package controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext c=new AnnotationConfigApplicationContext(Myconfig.class);
		Mobile c1=c.getBean(Mobile.class);
		c1.insert();
		
	}

}
