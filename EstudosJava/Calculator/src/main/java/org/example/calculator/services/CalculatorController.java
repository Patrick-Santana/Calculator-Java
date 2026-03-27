package org.example.calculator.services;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/calc")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    //localhost:8080/api/calc/add?numbers=
    @GetMapping("/add")
    public CalculationResult add(@RequestParam List<Double> numbers) {
        double result = calculatorService.add(numbers);
        return new CalculationResult("Addition", numbers, result);
    }

    @GetMapping("/subtract")

    public CalculationResult subtract(@RequestParam List<Double> numbers) {
        double result = calculatorService.subtract(numbers);
        return new CalculationResult("Subtraction", numbers, result);
    }

    @GetMapping("/mul")
    public CalculationResult multiply(@RequestParam List<Double> numbers) {
        double result = calculatorService.multiply(numbers);
        return new CalculationResult("Multiplication", numbers, result);
    }

    //http://localhost:8080/api/calc/root?numbers=125,625,3125&degree=5
    @GetMapping("/power")
    public CalculationResult power(@RequestParam List<Double> numbers, @RequestParam double degree ){
        double result = calculatorService.power(numbers,degree);
        String operationName= "Power (Degree " + degree + ")";
        return new CalculationResult(operationName,numbers,result);
    }
}
