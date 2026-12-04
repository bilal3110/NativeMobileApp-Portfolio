package com.bilal.portfolio.models;

import java.util.Collections;
import java.util.List;

/**
 * A service offering with its deliverables.
 */
public class Service {

    private final long id;
    private final String title;
    private final String summary;
    private List<String> deliverables = Collections.emptyList();

    public Service(long id, String title, String summary) {
        this.id = id;
        this.title = title;
        this.summary = summary;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public List<String> getDeliverables() {
        return deliverables;
    }

    public void setDeliverables(List<String> deliverables) {
        this.deliverables = deliverables == null
                ? Collections.<String>emptyList() : deliverables;
    }
}
