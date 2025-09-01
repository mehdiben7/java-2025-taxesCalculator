package com.mehdiben.calculimpots.taxes;

import com.mehdiben.calculimpots.InvalidIncomeException;
import com.mehdiben.calculimpots.models.Tax;

public class QuebecFederalEmploymentInsuranceTax implements Tax {

    private static final double EI_RATE = 0.0131;
    private static final double EI_MAX_CONTRIBUTION = 860.67;
    private static final double EI_MAX_INSURABLE_EARNINGS = 65_700;

    @Override
    public double getRate(double income) throws InvalidIncomeException {
        return calculateTax(income) / income;
    }

    @Override
    public double calculateTax(double income) throws InvalidIncomeException {
        if (income < 0) {
            throw new InvalidIncomeException("Income cannot be negative");
        } else if (income == 0) {
            return 0.0;
        }

        double insurableIncome = Math.min(income, EI_MAX_INSURABLE_EARNINGS);
        double contribution = insurableIncome * EI_RATE;

        return Math.min(contribution, EI_MAX_CONTRIBUTION);
    }
}
