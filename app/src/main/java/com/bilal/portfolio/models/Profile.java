package com.bilal.portfolio.models;

/**
 * Identity and availability details shown across the app.
 */
public class Profile {

    private final String name;
    private final String initials;
    private final String headline;
    private final String intro;
    private final String heroLine;
    private final String availability;
    private final String location;
    private final String workingPreference;
    private final String email;
    private final String phone;

    public Profile(String name, String initials, String headline, String intro, String heroLine,
                   String availability, String location, String workingPreference,
                   String email, String phone) {
        this.name = name;
        this.initials = initials;
        this.headline = headline;
        this.intro = intro;
        this.heroLine = heroLine;
        this.availability = availability;
        this.location = location;
        this.workingPreference = workingPreference;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getInitials() {
        return initials;
    }

    public String getHeadline() {
        return headline;
    }

    public String getIntro() {
        return intro;
    }

    public String getHeroLine() {
        return heroLine;
    }

    public String getAvailability() {
        return availability;
    }

    public String getLocation() {
        return location;
    }

    public String getWorkingPreference() {
        return workingPreference;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
