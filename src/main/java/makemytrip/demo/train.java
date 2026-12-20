package makemytrip.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class train {

    @GetMapping("/train")
    public String train() {
        return "abbbbbbbaffffffaaaaaaa train Service";
    }
}
