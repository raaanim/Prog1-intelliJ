package com.example.math.controller;

import com.example.math.entity.MultiplyRequest;
import org.springframework.web.bind.annotation.*;
import com.example.math.service.MathService;



@org.springframework.stereotype.Controller
@RequestMapping(path = "/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

        //localhost:8081/math/sum
        @GetMapping("/sum/{a}/{b}")
        public @ResponseBody int sum(@PathVariable int a, @PathVariable int b) {
            return mathService.sum(a,b);
        }

        //localhost:8081/math/sub
        @RequestMapping(path = "/sub/{a}/{b}")
        public @ResponseBody int sub(@PathVariable int a, @PathVariable int b) {
            return mathService.sub(a,b);
        }


        //localhost:8081/multiply
        @PostMapping(path = "/multiply")
        public int multiply(@RequestBody MultiplyRequest req) {
            return mathService.multiply(req.getA(), req.getB());
        }



        //localhost:8081/math/divide
        @GetMapping(path = "/divide/{a}/{b}")
        public @ResponseBody String divide(@PathVariable float a, @PathVariable float b) {
          return mathService.divide(a,b);

        }

    }

