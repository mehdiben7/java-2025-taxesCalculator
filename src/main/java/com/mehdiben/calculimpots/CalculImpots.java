package com.mehdiben.calculimpots;

import com.mehdiben.calculimpots.models.Tax;
import com.mehdiben.calculimpots.taxes.*;

public class CalculImpots {

    static double getNetIncome(double income, Tax[] taxes) throws InvalidIncomeException {
        double totalTax = 0.0;
        for (Tax tax : taxes) {
            totalTax += tax.calculateTax(income);
        }
        return income - totalTax;
    }

    static double getCorrectMonthlyHabitationCost(double netIncome, double ratioOfNetIncome) {
        return netIncome * ratioOfNetIncome / 12;
    }

    static double getIncomeFromNetIncome(double netIncome, Tax[] taxes) throws InvalidIncomeException {
        double low = netIncome;
        double high = netIncome * 2; // Initial guess

        while (low < high) {
            double mid = (low + high) / 2;
            double calculatedNetIncome = getNetIncome(mid, taxes);

            if (Math.abs(calculatedNetIncome - netIncome) < 0.01) {
                return mid; // Found the income that gives the desired net income
            } else if (calculatedNetIncome < netIncome) {
                low = mid + 0.01; // Increase income
            } else {
                high = mid - 0.01; // Decrease income
            }
        }

        throw new InvalidIncomeException("Unable to determine gross income from net income");
    }

    static double getGrossIncomeForTaxRateMonteCarlo(double targetTaxRate, Tax[] taxes, int iterations) throws InvalidIncomeException {
        double bestIncome = 0.0;
        double smallestDifference = Double.MAX_VALUE;

        for (int i = 0; i < iterations; i++) {
            double income = Math.random() * 200_000; // Random income between 0 and 200,000
            double totalTax = 0.0;

            for (Tax tax : taxes) {
                totalTax += tax.calculateTax(income);
            }

            double effectiveTaxRate = totalTax / income;
            double difference = Math.abs(effectiveTaxRate - targetTaxRate);

            if (difference < smallestDifference) {
                smallestDifference = difference;
                bestIncome = income;
            }
        }

        return bestIncome;
    }

    static double getAverageTaxRate(double fromIncome, double toIncome, double intervalIncome, Tax[] taxes) throws InvalidIncomeException {
        if (fromIncome < 0 || toIncome < 0 || intervalIncome <= 0 || fromIncome >= toIncome) {
            throw new InvalidIncomeException("Invalid income range or interval");
        }

        double totalRate = 0.0;
        int count = 0;

        for (double income = fromIncome; income <= toIncome; income += intervalIncome) {
            double totalTax = 0.0;
            for (Tax tax : taxes) {
                totalTax += tax.calculateTax(income);
            }
            totalRate += totalTax / income;
            count++;
        }

        return totalRate / count;
    }

    public static void main(String[] args) {
        final Tax[] TAXES = {
                new QuebecFederalEmploymentInsuranceTax(),
                new QuebecParentalInsuranceTax(),
                new QuebecPensionTax(),
                new QuebecProvincialIncomeTax(),
                new FederalIncomeTax()
        };

        final double INCOME = 1920.0;

        try {
            double netIncome = getNetIncome(INCOME, TAXES);
            System.out.printf("Net income for a gross income of %.2f is: %.2f%n", INCOME, netIncome);

            double correctMonthlyHabitationCost = getCorrectMonthlyHabitationCost(netIncome, 0.60);
            System.out.printf("Correct monthly habitation cost (60%% of net income): %.2f%n", correctMonthlyHabitationCost);

            double totalTax = INCOME - netIncome;
            System.out.printf("Total tax for a gross income of %.2f is: %.2f%n", INCOME, totalTax);

            double effectiveTaxRate = 1 - (netIncome / INCOME);
            System.out.printf("Effective tax rate for a gross income of %.2f is: %.2f%%%n", INCOME, effectiveTaxRate * 100);

        } catch (InvalidIncomeException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
