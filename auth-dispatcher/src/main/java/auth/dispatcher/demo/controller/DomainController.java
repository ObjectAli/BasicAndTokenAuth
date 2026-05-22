package auth.dispatcher.demo.controller;

import auth.dispatcher.demo.model.RestResult;
import auth.dispatcher.demo.service.GetAllDomainsUseCase;
import auth.dispatcher.demo.service.GetDomainByNameUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping(path="/api/domains", produces="application/json")
public class DomainController {

    @Autowired
    private GetAllDomainsUseCase getAllDomainsUseCase;

    @Autowired
    private GetDomainByNameUseCase getDomainByNameUseCase;

    @GetMapping
    public RestResult findAll(Authentication authentication){
        Map<String, String> authBody = AuthUtils.getRequestAuthor(authentication);

        return new RestResult(authBody, getAllDomainsUseCase.execute());
    }

    @GetMapping("/name/{name}")
    public RestResult findByName(
            Authentication authentication,
            @PathVariable String name
    ){
        Map<String, String> authBody = AuthUtils.getRequestAuthor(authentication);

        return new RestResult(authBody, getDomainByNameUseCase.execute(name));
    }
}