package com.mehdiben.calculimpots.models;

import com.mehdiben.calculimpots.InvalidIncomeException;

/**
 *  Represents a tax of any kind either income tax or social contributions
 */
public interface Tax {

    /**
     * Gets the effective rate of the tax
     * @return rate of the tax
     */
    double getRate(double income) throws InvalidIncomeException;

    /**
     * Computes how much of the tax is to be paid for a given income
     *  uses the brackets defined in the subclass
     *
     * @param income Gross income
     * @throws InvalidIncomeException if income is negative
     * @return Tax amount to be paid
     */
    double calculateTax(double income) throws InvalidIncomeException;
}
