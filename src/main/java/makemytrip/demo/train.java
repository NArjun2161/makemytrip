package makemytrip.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class train {

    @GetMapping("/train")
    public String train() {
        return "big train Service";
    public String train() {
        return "hello hello hello train Service";
    }
}
