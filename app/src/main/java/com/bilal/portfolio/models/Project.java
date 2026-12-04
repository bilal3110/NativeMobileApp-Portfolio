package com.bilal.portfolio.models;

import java.util.Collections;
import java.util.List;

/**
 * A portfolio project, including the technology tags, engineering highlights
 * and the category filters it belongs to.
 */
public class Project {

    private long id;
    private final String name;
    private final String category;
    private final String summary;
    private final String role;
    private final String engagement;
    private final String organization;
    private final String market;
    private final boolean isPrivate;
    private final boolean isFeatured;
    private final boolean isCompact;
    private final String overview;
    private final String problem;
    private final String approach;
    private final String detailNote;
    private final String linkKey;

    private List<String> tags = Collections.emptyList();
    private List<String> highlights = Collections.emptyList();
    private List<String> filterKeys = Collections.emptyList();

    public Project(long id, String name, String category, String summary, String role,
                   String engagement, String organization, String market, boolean isPrivate,
                   boolean isFeatured, boolean isCompact, String overview, String problem,
                   String approach, String detailNote, String linkKey) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.summary = summary;
        this.role = role;
        this.engagement = engagement;
        this.organization = organization;
        this.market = market;
        this.isPrivate = isPrivate;
        this.isFeatured = isFeatured;
        this.isCompact = isCompact;
        this.overview = overview;
        this.problem = problem;
        this.approach = approach;
        this.detailNote = detailNote;
        this.linkKey = linkKey;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSummary() {
        return summary;
    }

    public String getRole() {
        return role;
    }

    public String getEngagement() {
        return engagement;
    }

    public String getOrganization() {
        return organization;
    }

    public String getMarket() {
        return market;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public boolean isFeatured() {
        return isFeatured;
    }

    public boolean isCompact() {
        return isCompact;
    }

    public String getOverview() {
        return overview;
    }

    public String getProblem() {
        return problem;
    }

    public String getApproach() {
        return approach;
    }

    public String getDetailNote() {
        return detailNote;
    }

    public String getLinkKey() {
        return linkKey;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags == null ? Collections.<String>emptyList() : tags;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    public void setHighlights(List<String> highlights) {
        this.highlights = highlights == null ? Collections.<String>emptyList() : highlights;
    }

    public List<String> getFilterKeys() {
        return filterKeys;
    }

    public void setFilterKeys(List<String> filterKeys) {
        this.filterKeys = filterKeys == null ? Collections.<String>emptyList() : filterKeys;
    }

    /** @return true when the project exposes an owner or engagement role. */
    public boolean hasRole() {
        return role != null && !role.trim().isEmpty();
    }

    public boolean hasOrganization() {
        return organization != null && !organization.trim().isEmpty();
    }

    public boolean hasMarket() {
        return market != null && !market.trim().isEmpty();
    }

    public boolean hasDetailNote() {
        return detailNote != null && !detailNote.trim().isEmpty();
    }

    public boolean hasLinkKey() {
        return linkKey != null && !linkKey.trim().isEmpty();
    }
}
