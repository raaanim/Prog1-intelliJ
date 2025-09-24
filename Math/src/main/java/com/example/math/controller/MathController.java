package com.example.math.controller;

import org.springframework.web.bind.annotation.*;
import com.example.math.service.MathService;

@RestController
@RequestMapping("/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/sum/{a}/{b}")
    public int sum(@PathVariable int a, @PathVariable int b) {
        return mathService.sum(a, b);
    }

    @GetMapping("/sub/{a}/{b}")
    public int sub(@PathVariable int a, @PathVariable int b) {
        return mathService.sub(a, b);
    }

    @PostMapping("/multiply")
    public int multiply(@RequestBody com.example.math.controller.MultiplyRequest req) {
        return mathService.multiply(req.getA(), req.getB());
    }

    @GetMapping("/divide/{a}/{b}")
    public String divide(@PathVariable float a, @PathVariable float b) {
        return mathService.divide(a, b);
    }
}
