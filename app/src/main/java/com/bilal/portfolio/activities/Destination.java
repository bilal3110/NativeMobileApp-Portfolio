package com.bilal.portfolio.activities;

import com.bilal.portfolio.R;

/**
 * The destinations of the app.
 *
 * <p>The five primary destinations are shown in the bottom navigation bar.
 * The remaining destinations are opened from a screen and stay on the back
 * stack, so the back button always returns to where the visitor came from.</p>
 */
public enum Destination {

    HOME("home", R.id.nav_home),
    ABOUT("about", R.id.nav_about),
    PROJECTS("projects", R.id.nav_projects),
    SKILLS("skills", R.id.nav_skills),
    CONTACT("contact", R.id.nav_contact),

    EXPERIENCE("experience", 0),
    SERVICES("services", 0),
    APPROACH("approach", 0),
    TESTIMONIALS("testimonials", 0);

    private final String tag;
    private final int menuId;

    Destination(String tag, int menuId) {
        this.tag = tag;
        this.menuId = menuId;
    }

    public String getTag() {
        return tag;
    }

    public int getMenuId() {
        return menuId;
    }

    public boolean isPrimary() {
        return menuId != 0;
    }

    /** @return the destination for a bottom navigation item id, or null. */
    public static Destination fromMenuId(int menuId) {
        for (Destination destination : values()) {
            if (destination.menuId == menuId && destination.menuId != 0) {
                return destination;
            }
        }
        return null;
    }
}
