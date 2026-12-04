package com.bilal.portfolio.models;

import java.util.Collections;
import java.util.List;

/**
 * A role in the professional timeline.
 */
public class Experience {

    private final long id;
    private final String role;
    private final String organization;
    private final String period;
    private final String summary;
    private final String focus;

    private List<String> contributions = Collections.emptyList();
    private List<String> technologies = Collections.emptyList();

    public Experience(long id, String role, String organization, String period,
                      String summary, String focus) {
        this.id = id;
        this.role = role;
        this.organization = organization;
        this.period = period;
        this.summary = summary;
        this.focus = focus;
    }

    public long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getOrganization() {
        return organization;
    }

    public String getPeriod() {
        return period;
    }

    public String getSummary() {
        return summary;
    }

    public String getFocus() {
        return focus;
    }

    public List<String> getContributions() {
        return contributions;
    }

    public void setContributions(List<String> contributions) {
        this.contributions = contributions == null
                ? Collections.<String>emptyList() : contributions;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<String> technologies) {
        this.technologies = technologies == null
                ? Collections.<String>emptyList() : technologies;
    }

    public boolean hasOrganization() {
        return organization != null && !organization.trim().isEmpty();
    }
}
