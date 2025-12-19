package Steriotype;

import org.springframework.stereotype.Component;

@Component
public class Applogger {
	public void log(String message) {
		System.out.println("LOG:"+message);
	}
}
