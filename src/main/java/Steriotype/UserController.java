package Steriotype;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private Applogger logger;

    public void handleRequest() {
        String result = userService.processUser();
        logger.log(result);
    }
}
