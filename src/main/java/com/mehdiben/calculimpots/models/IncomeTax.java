package com.mehdiben.calculimpots.models;

import com.mehdiben.calculimpots.InvalidIncomeException;

/**
 * Abstract class representing an income tax system
 * Subclasses must define the tax brackets by implementing the <code>Bracket[] getBrackets()</code> method
 */
public abstract class IncomeTax implements Tax {

    protected abstract Bracket[] getBrackets();

    @Override
    public double getRate(double income) throws InvalidIncomeException {
        return calculateTax(income) / income;
    }

    @Override
    public double calculateTax(double income) throws InvalidIncomeException {
        if (income < 0) {
            throw new InvalidIncomeException("Income cannot be negative");
        }

        double tax = 0.0;
        Bracket[] brackets = getBrackets();

        for (Bracket bracket : brackets) {
            if (income > bracket.lowerBound()) {
                double taxableIncomeInBracket;
                if (bracket.upperBound() == null || income < bracket.upperBound()) {
                    taxableIncomeInBracket = income - bracket.lowerBound();
                } else {
                    taxableIncomeInBracket = bracket.upperBound() - bracket.lowerBound();
                }
                tax += taxableIncomeInBracket * bracket.rate();
            } else {
                break;
            }
        }

        return tax;
    }
}
