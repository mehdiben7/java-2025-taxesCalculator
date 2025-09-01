package com.mehdiben.calculimpots.taxes;

import com.mehdiben.calculimpots.InvalidIncomeException;
import com.mehdiben.calculimpots.models.Tax;

public class QuebecParentalInsuranceTax implements Tax {
    private static final double RQAP_RATE = 0.00494;
    private static final double RQAP_MAX_CONTRIBUTION = 484.12;
    private static final double RQAP_MAX_INSURABLE_EARNINGS = 98_000.0;

    @Override
    public double getRate(double income) throws InvalidIncomeException {
        return calculateTax(income) / income;
    }

    @Override
    public double calculateTax(double income) throws InvalidIncomeException {
        if (income <= 0) {
            return 0.0;
        }

        double taxableIncome = Math.min(income, RQAP_MAX_INSURABLE_EARNINGS);
        double contribution = taxableIncome * RQAP_RATE;

        return Math.min(contribution, RQAP_MAX_CONTRIBUTION);
    }
}
