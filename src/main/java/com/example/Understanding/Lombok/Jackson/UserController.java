package com.example.Understanding.Lombok.Jackson;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/getUser")
    public User getUser(){
        return new User("saba",27);
    }

    @PostMapping("/postUser")
    public User createUser(@RequestBody User user){

        return user;
    }
}
/**
 * What happens here?
 * When a client sends a GET request to /users, Spring Boot calls getUser() and returns a User object.
 *
 * Jackson automatically serializes the User object to JSON (e.g., {"name":"Alice","age":25}).
 *
 * When a client sends a POST request to /users with a JSON body like {"name":"Bob","age":30}, Spring Boot uses Jackson to deserialize that JSON into a User object.
 *
 * Lombok’s no-args constructor and setters help Jackson create and populate the object.
 *
 * The controller then returns the User, which Jackson serializes back to JSON.
 * Lombok:
 * Helps reduce boilerplate code by automatically generating things like constructors, getters, setters, equals(), hashCode(), and more. It keeps your Java classes clean and concise.
 *
 * Jackson:
 * Handles JSON processing — converting Java objects to JSON (serialization) and JSON to Java objects (deserialization). Spring Boot uses Jackson by default for handling JSON in REST APIs.
 *
 */