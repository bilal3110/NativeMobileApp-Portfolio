package com.bilal.portfolio.models;

import java.util.Collections;
import java.util.List;

/**
 * A group of related technical skills.
 */
public class SkillGroup {

    private final long id;
    private final String title;
    private final String description;
    private List<String> skills = Collections.emptyList();

    public SkillGroup(long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null ? Collections.<String>emptyList() : skills;
    }
}
