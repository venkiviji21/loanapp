package loanapp;

public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Loan Management App is running!";
    }

    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return "Welcome, " + name + "!";
    }
}
