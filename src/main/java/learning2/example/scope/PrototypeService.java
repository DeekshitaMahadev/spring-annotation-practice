package learning2.example.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
@Scope("prototype")
public class PrototypeService {

	public PrototypeService() {
		super();
		System.out.println("PrototypeService CREATED (New object each time)");
   
	}
	@PostConstruct
    public void init() {
        System.out.println("PrototypeService @PostConstruct RUNNING");
    }
	
}
