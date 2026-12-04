package com.bilal.portfolio.models;

/**
 * A client testimonial shown in the swipeable feedback carousel.
 */
public class Testimonial {

    private final long id;
    private final String name;
    private final String role;
    private final String project;
    private final String rating;
    private final String quote;
    private final String relatedWork;

    public Testimonial(long id, String name, String role, String project, String rating,
                       String quote, String relatedWork) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.project = project;
        this.rating = rating;
        this.quote = quote;
        this.relatedWork = relatedWork;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getProject() {
        return project;
    }

    public String getRating() {
        return rating;
    }

    public String getQuote() {
        return quote;
    }

    public String getRelatedWork() {
        return relatedWork;
    }
}
