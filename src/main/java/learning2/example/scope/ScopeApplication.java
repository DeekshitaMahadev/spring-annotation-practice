package learning2.example.scope;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ScopeApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ScopeApplication.class, args);
		System.out.println(">>> Getting LazyService Bean...");
        LazyService lazy = context.getBean(LazyService.class);
        System.out.println(">>> Getting PrototypeService Bean 1...");
        PrototypeService p1 = context.getBean(PrototypeService.class);
        System.out.println(">>> Getting PrototypeService Bean 2...");
        PrototypeService p2 = context.getBean(PrototypeService.class);

        System.out.println("Are p1 and p2 same? " + (p1 == p2));
        
//        context.close();  // closes Spring container → triggers @PreDestroy
    }
}


 