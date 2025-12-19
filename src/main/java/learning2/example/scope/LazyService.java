package learning2.example.scope;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
@Component
@Lazy
public class LazyService {

	public LazyService() {
		super();
		System.out.println("LazyService CREATED (Lazy Initialization)");
	}
	@PostConstruct
    public void init() {
        System.out.println("LazyService @PostConstruct RUNNING");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("LazyService @PreDestroy RUNNING");
    }
}

