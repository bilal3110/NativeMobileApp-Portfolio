package com.bilal.portfolio.models;

/**
 * A single headline statistic, for example "2+ / Development experience".
 */
public class QuickFact {

    private final String value;
    private final String label;

    public QuickFact(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }
}
