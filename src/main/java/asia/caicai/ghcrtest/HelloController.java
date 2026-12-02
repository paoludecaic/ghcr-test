package asia.caicai.ghcrtest;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping(value = "/hello")
@RequiredArgsConstructor
public class HelloController {

    @GetMapping
    public String hello(){
        return "Hello World";
    }


}
