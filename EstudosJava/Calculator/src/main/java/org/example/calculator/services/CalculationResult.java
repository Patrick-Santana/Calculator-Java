package org.example.calculator.services;

import java.util.List;

public record CalculationResult(String operation, List<Double> inputs, double result) {
}
