package learning2.example.scope;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
@Component
public class EagerService {

	public EagerService() {
		super();
		System.out.println("EagerService CREATED (Default Eager Initialization)");
    
	}
	@PostConstruct
    public void init() {
        System.out.println("EagerService @PostConstruct RUNNING");
    }
	@PreDestroy
    public void destroy() {
        System.out.println("EagerService @PreDestroy RUNNING");
    }
}
