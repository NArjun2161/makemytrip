package makemytrip.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class payment {

    @GetMapping("/payment")
    public String payment() {
        return "Welcome to payment Service";
    }
}