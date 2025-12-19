package learning2.example.scope;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
class Normal{
	
}
@Component
@Scope(value=ConfigurableBeanFactory.SCOPE_PROTOTYPE)
class Prototype{
	
}
@ComponentScan("learning2.example.scope")
public class DifNorPro {
	
	public static void main(String[] args) {
		try(var context = new AnnotationConfigApplicationContext(DifNorPro.class)){
			System.out.println(context.getBean(Prototype.class));
			System.out.println(context.getBean(Prototype.class));
			System.out.println(context.getBean(Prototype.class));
			System.out.println(context.getBean(Normal.class));
			System.out.println(context.getBean(Normal.class));
		}

	}

}
