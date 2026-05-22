package auth.gateway;

import auth.gateway.model.GatewayUser;
import auth.gateway.repository.GatewayUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthGatewayUserLoader {

    @Autowired
    private GatewayUserRepository users;

    @Bean
    public CommandLineRunner initUsers() {
        return args -> {
            users.add(new GatewayUser(101L, "ali_norbobaev", "Java developer", "{noop}pass123", "READ_KFC"));
            users.add(new GatewayUser(102L, "olga_sokolova", "Frontend developer", "{noop}pass131", "READ_TWIX"));
            users.add(new GatewayUser(103L, "sergey_kozlov", "Backend developer", "{noop}pass415", "READ_SIT"));
            users.add(new GatewayUser(104L, "tatyana_vasilieva", "Project manager", "{noop}pass192", "READ_KFC"));
        };
    }
}
