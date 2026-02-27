package ie.atu.week34_sem2.service;

import org.springframework.stereotype.Service;

public class CalculatorService {

    @Service
    public int add(int a, int b){
        return a+b;
    }

    public int divide(int a, int b){
        return a/b;
    }
}
