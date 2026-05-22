package auth.dispatcher.demo;

import auth.dispatcher.demo.dto.User;
import auth.dispatcher.demo.dto.UserDomainLink;
import auth.dispatcher.demo.repository.DomainRepository;
import auth.dispatcher.demo.repository.UserDomainLinkRepository;
import auth.dispatcher.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    UserRepository users = new UserRepository();
    DomainRepository domains = new DomainRepository();
    UserDomainLinkRepository secretLinks = new UserDomainLinkRepository();

    @Bean
    public CommandLineRunner initUsers() {
        return args -> {
            users.add(new User(101L, "alex_kuznetsov", "Senior developer", "{noop}pass123", true));
            users.add(new User(102L, "maria_volkova", "Team lead", "{noop}pass456", false));
            users.add(new User(103L, "ivan_petrov", "QA engineer", "{noop}pass789", false));
            users.add(new User(104L, "elena_smirnova", "Product owner", "{noop}pass101", true));
            users.add(new User(105L, "dmitry_ivanov", "DevOps engineer", "{noop}pass112", false));
            users.add(new User(106L, "olga_sokolova", "Frontend developer", "{noop}pass131", false));
            users.add(new User(107L, "sergey_kozlov", "Backend developer", "{noop}pass415", false));
            users.add(new User(108L, "anna_romanova", "Data analyst", "{noop}pass161", false));
            users.add(new User(109L, "pavel_morozov", "Security engineer", "{noop}pass718", false));
            users.add(new User(110L, "tatyana_vasilieva", "Project manager", "{noop}pass192", false));
        };
    }

    @Bean
    public CommandLineRunner initDomains() {
        return args -> {
            domains.add(new auth.dispatcher.demo.dto.Domain(201L, "KFC"));
            domains.add(new auth.dispatcher.demo.dto.Domain(202L, "TWIX"));
            domains.add(new auth.dispatcher.demo.dto.Domain(203L, "FIX"));
            domains.add(new auth.dispatcher.demo.dto.Domain(204L, "VVTR"));
            domains.add(new auth.dispatcher.demo.dto.Domain(205L, "SIT"));
            domains.add(new auth.dispatcher.demo.dto.Domain(206L, "PRAT"));
            domains.add(new auth.dispatcher.demo.dto.Domain(207L, "SSCE"));
            domains.add(new auth.dispatcher.demo.dto.Domain(208L, "SKAT"));
            domains.add(new auth.dispatcher.demo.dto.Domain(209L, "KART"));
            domains.add(new auth.dispatcher.demo.dto.Domain(210L, "KVART"));
        };
    }

    @Bean
    public CommandLineRunner initSecretLinks() {
        return args -> {
            secretLinks.add(new UserDomainLink(301L, 101L, 201L,"READ"));
            secretLinks.add(new UserDomainLink(302L, 102L, 202L,"READ"));
            secretLinks.add(new UserDomainLink(303L, 103L, 203L,"READ"));
            secretLinks.add(new UserDomainLink(304L, 104L, 204L,"READ"));
            secretLinks.add(new UserDomainLink(305L, 105L, 205L,"READ"));
            secretLinks.add(new UserDomainLink(306L, 106L, 206L,"READ"));
            secretLinks.add(new UserDomainLink(307L, 107L, 207L,"READ"));
            secretLinks.add(new UserDomainLink(308L, 108L, 208L,"READ"));
            secretLinks.add(new UserDomainLink(309L, 109L, 209L,"READ"));
            secretLinks.add(new UserDomainLink(310L, 110L, 210L,"READ"));
        };
    }
}
