package com.bilal.portfolio.models;

/**
 * Education entry shown on the About screen.
 */
public class EducationEntry {

    private final String degree;
    private final String institution;

    public EducationEntry(String degree, String institution) {
        this.degree = degree;
        this.institution = institution;
    }

    public String getDegree() {
        return degree;
    }

    public String getInstitution() {
        return institution;
    }
}
