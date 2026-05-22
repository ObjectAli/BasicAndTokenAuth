package auth.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(value = {
        "auth.gateway",
        "auth.gateway.config",
        "auth.gateway.controller",
        "auth.gateway.model",
        "auth.gateway.repository",
        "auth.gateway.provider",
        "auth.gateway.contract"
//        "auth.dispatcher.demo",
})
@SpringBootApplication
public class AuthGatewayStarter {

    public static void main(String[] args) {
        SpringApplication.run(AuthGatewayStarter.class, args);
    }
}