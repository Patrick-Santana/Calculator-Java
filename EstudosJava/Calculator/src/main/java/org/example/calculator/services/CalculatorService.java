package org.example.calculator.services;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculatorService {
    public  double add(List<Double> numbers) {
        if (numbers.isEmpty() || numbers == null ) return 0.0;
        return numbers.stream().
                mapToDouble(Double::doubleValue)
                .sum();
    }

    public  double subtract( List<Double> numbers) {

        if (numbers.isEmpty() || numbers == null ) return 0.0;
        double result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result -= numbers.get(i);
        }
        return result;
    }

    public  double multiply(List<Double> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0;
        return  numbers.stream().
                mapToDouble(Double::doubleValue)
                .reduce(1, (a, b) -> a * b);
    }

    public double power(List<Double> numbers, double degree){
        if (degree == 0) {
            throw new IllegalArgumentException("O grau da raiz não pode ser zero.");
        }
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        double sum = numbers.stream().mapToDouble(Double::doubleValue).sum();
        return Math.pow(sum, 1.0/degree);
    }


}
