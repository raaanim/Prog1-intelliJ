package com.example.calcolatrice;

import org.springframework.web.bind.annotation.*;


@org.springframework.stereotype.Controller
    public class Controller {

        //localhost:8080/somma
        @GetMapping(path = "/somma/{a}/{b}")
        public @ResponseBody float somma(@PathVariable float a, @PathVariable float b) {
            return a+b;
        }

        //localhost:8080/diff
        @PostMapping(path = "/diff/{a}/{b}")
        public @ResponseBody
        int diff(@PathVariable int a, @PathVariable int b) {
            return a-b;
        }

        //localhost:8080/div
        @GetMapping(path = "/div/{a}/{b}")
        public @ResponseBody String div(@PathVariable float a, @PathVariable float b) {
            float risultato = a /b;
            if (b == 0) {
                return "Impossibile";
            } else {
                return "Il risultato è " + (a / b);

            }
        }
        //localhost:8080/molt
        @PostMapping(path = "/molt/{a}/{b}")
        public @ResponseBody
        int molt(@PathVariable int a, @PathVariable int b) {
            return a*b;
        }


    }


