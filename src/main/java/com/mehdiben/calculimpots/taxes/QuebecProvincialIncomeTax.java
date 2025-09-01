package com.mehdiben.calculimpots.taxes;

import com.mehdiben.calculimpots.models.Bracket;
import com.mehdiben.calculimpots.models.IncomeTax;

public class QuebecProvincialIncomeTax extends IncomeTax {
    private final Bracket[] BRACKETS = {
            new Bracket(0, 53_255.0, 0.14),
            new Bracket(53_255.0, 106_495.0, 0.19),
            new Bracket(106_495.0, 129_590.0, 0.24),
            new Bracket(129_590.0, null, 0.2575)
    };

    @Override
    protected Bracket[] getBrackets() {
        return this.BRACKETS;
    }
}
