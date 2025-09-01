package com.mehdiben.calculimpots.taxes;

import com.mehdiben.calculimpots.InvalidIncomeException;
import com.mehdiben.calculimpots.models.Tax;

public class QuebecPensionTax implements Tax {

    private static final double GENERAL_EXEMPTION = 3500.0;
    private static final double BASE_RATE = 0.064;
    private static final double ADDITIONAL_RATE = 0.04;
    private static final double MAX_BASE_INCOME = 71_300.0;
    private static final double MAX_EXTRA_INCOME = 81_200.0;

    @Override
    public double getRate(double income) throws InvalidIncomeException {
        return calculateTax(income) / income;
    }

    @Override
    public double calculateTax(double income) throws InvalidIncomeException {
        if (income < 0) {
            throw new InvalidIncomeException("Income cannot be negative");
        } else if (income <= GENERAL_EXEMPTION) {
            return 0.0;
        }

        double taxableBase = Math.min(income, MAX_BASE_INCOME) - GENERAL_EXEMPTION;
        double pension = taxableBase * BASE_RATE;

        if (income > MAX_BASE_INCOME) {
            double taxableExtra = Math.min(income, MAX_EXTRA_INCOME) - MAX_BASE_INCOME;
            pension += taxableExtra * ADDITIONAL_RATE;
        }

        return pension;
    }
}
