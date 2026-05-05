package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mth.models.Users;
import mth.services.UsersService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UsersService usersService;

   
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Users user) {
        return ResponseEntity.ok(usersService.signup(user));
    }

    
    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody Users user) {
        return ResponseEntity.ok(usersService.signin(user));
    }

    
    @GetMapping("/welcome")
    public ResponseEntity<String> welcomeNote() {
        return ResponseEntity.ok("hiiiii");
    }
}