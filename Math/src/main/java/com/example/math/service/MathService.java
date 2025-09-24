package com.example.math.service;

import org.springframework.stereotype.Service;

@Service
public class MathService {
    public int sum(int a, int b) {
        return a+b;
    }
    public int sub(int a, int b) {
        return a-b;
    }
    public int multiply(int a, int b) {
        return a*b;
    }
    public String divide(float a, float b) {
        if (b == 0) {
            return "There's no way you can divide by 0";
        }
        else{
            return "Result: " + (a/b);
        }

    }



}
