package Steriotype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
@ComponentScan("Steriotype")
public class MainApp {
	public static void main(String[] args) {
		try(var context = new AnnotationConfigApplicationContext(MainApp.class)){
			UserController  controller = context.getBean(UserController.class);
			controller.handleRequest();
		}
	}
}
