package com.bilal.portfolio.models;

/**
 * One numbered working principle.
 */
public class ApproachPrinciple {

    private final int number;
    private final String title;
    private final String description;

    public ApproachPrinciple(int number, String title, String description) {
        this.number = number;
        this.title = title;
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}
