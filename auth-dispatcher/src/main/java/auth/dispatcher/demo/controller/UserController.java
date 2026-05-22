package auth.dispatcher.demo.controller;

import auth.dispatcher.demo.model.RestResult;
import auth.dispatcher.demo.service.GetAllUsersUseCase;
import auth.dispatcher.demo.service.GetUserByNameUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(path="/api/users", produces="application/json")
public class UserController {

    @Autowired
    private GetAllUsersUseCase getAllUsersUseCase;

    @Autowired
    private GetUserByNameUseCase getUserByNameUseCase;

    @GetMapping
    public RestResult findAll(Authentication authentication){
        Map<String, String> authBody = AuthUtils.getRequestAuthor(authentication);

        return new RestResult(authBody, getAllUsersUseCase.execute());
    }

    @GetMapping("/name/{name}")
    public RestResult findByName(
            Authentication authentication,
            @PathVariable String name
    ){
        Map<String, String> authBody = AuthUtils.getRequestAuthor(authentication);

        return new RestResult(authBody, getUserByNameUseCase.execute(name));
    }
 }
