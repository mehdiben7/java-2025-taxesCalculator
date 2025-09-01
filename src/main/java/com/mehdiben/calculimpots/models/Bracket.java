package com.mehdiben.calculimpots.models;

/**
 * A tax bracket
 * @param lowerBound The lower bound of the bracket (inclusive). Must be >= 0
 * @param upperBound The upper bound of the bracket (exclusive). Can be null to indicate no upper bound
 * @param rate The tax rate for this bracket (between 0 and 1)
 */
public record Bracket(double lowerBound, Double upperBound, Double rate) {
}
