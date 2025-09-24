package com.example.math.controller;

import org.springframework.web.bind.annotation.*;
import com.example.math.service.MathService;



@org.springframework.stereotype.Controller
@RequestMapping(path = "/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

        //localhost:8081/sum
        @GetMapping("/sum/{a}/{b}")
        public @ResponseBody int sum(@PathVariable int a, @PathVariable int b) {
            return mathService.sum(a,b);
        }

        //localhost:8081/sub
        @RequestMapping(path = "/sub/{a}/{b}")
        public @ResponseBody int sub(@PathVariable int a, @PathVariable int b) {
            return mathService.sub(a,b);
        }

    /*
        //localhost:8081/multiply
        @PostMapping(path = "/sub/{a}/{b}")
        public int multiply(@RequestBody MultiplyRequest req) {
            return mathService.multiply(req.geta(), req.getb());
        }

    */

        //localhost:8081/divide
        @GetMapping(path = "/divide/{a}/{b}")
        public @ResponseBody String divide(@PathVariable float a, @PathVariable float b) {
          return mathService.divide(a,b);

        }

    }

