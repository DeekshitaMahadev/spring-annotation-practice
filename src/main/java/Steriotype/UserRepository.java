package Steriotype;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
	 public String getUserFromDB() {
	        return "User fetched from Database";
	    }

}
