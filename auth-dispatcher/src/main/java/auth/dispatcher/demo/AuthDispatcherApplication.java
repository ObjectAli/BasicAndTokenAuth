package auth.dispatcher.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(value = {
        "auth.dispatcher.demo",
        "auth.dispatcher.demo.config",
        "auth.dispatcher.demo.controller",
        "auth.dispatcher.demo.dto",
        "auth.dispatcher.demo.repository",
        "auth.dispatcher.demo.service"
//        "auth.dispatcher.demo",
})
public class AuthDispatcherApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthDispatcherApplication.class, args);
    }
}