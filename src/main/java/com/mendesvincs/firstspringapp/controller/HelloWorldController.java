package com.mendesvincs.firstspringapp.controller;

import com.mendesvincs.firstspringapp.domain.User;
import com.mendesvincs.firstspringapp.service.HelloWorldService;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

    private HelloWorldService helloWorldService;

    public HelloWorldController (HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }

    @GetMapping
    public String helloWorldgGet() {
        return helloWorldService.helloWorld("Vinicius");
    }
    @PostMapping
    public String helloWorldPost(@RequestBody User body) {
        return "Hello world " + body.getName();
    }
    @PostMapping("/{id}")
    public String helloWorldPostURL(@PathVariable String id, @RequestParam(value = "filter", defaultValue = "nenhum") String filter ,@RequestBody User body) {
        return "Hello world " + body.getName() + " " + id + " " + filter;
    }
    // http://localhost:8080/hello-world/1?filter=2
}
