package com.mehdiben.calculimpots.taxes;

import com.mehdiben.calculimpots.models.Bracket;
import com.mehdiben.calculimpots.models.IncomeTax;

public class FederalIncomeTax extends IncomeTax {
    private final Bracket[] BRACKETS = {
            new Bracket(0, 57_375.0, 0.145),
            new Bracket(57_375.0, 114_750.0, 0.205),
            new Bracket(114_750.0, 177_882.0, 0.26),
            new Bracket(177_882.0, 253_414.0, 0.29),
            new Bracket(253_414.0, null, 0.33)
    };

    @Override
    protected Bracket[] getBrackets() {
        return this.BRACKETS;
    }
}
