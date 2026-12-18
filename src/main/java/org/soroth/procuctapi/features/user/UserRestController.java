package org.soroth.procuctapi.features.user;

import lombok.RequiredArgsConstructor;
import org.soroth.procuctapi.features.user.dto.CreateUserRequest;
import org.soroth.procuctapi.features.user.dto.UserResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserRestController {
    private  final  UserService userService;

    @GetMapping
    public  List<UserResponse>getUser(){
        return  userService.getAllUser();
    }
    @PostMapping
    public UserResponse createNew(@RequestBody CreateUserRequest request){
        return userService.createUser(request);
    }
}
