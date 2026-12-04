package com.bilal.portfolio;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import com.bilal.portfolio.activities.Destination;
import com.bilal.portfolio.models.ContactChannel;
import com.bilal.portfolio.models.Project;

import org.junit.Test;

/**
 * Unit tests for the parts of the portfolio that do not need Android runtime.
 */
public class PortfolioLogicTest {

    @Test
    public void menuIdsMapToPrimaryDestinations() {
        assertEquals(Destination.HOME, Destination.fromMenuId(R.id.nav_home));
        assertEquals(Destination.ABOUT, Destination.fromMenuId(R.id.nav_about));
        assertEquals(Destination.PROJECTS, Destination.fromMenuId(R.id.nav_projects));
        assertEquals(Destination.SKILLS, Destination.fromMenuId(R.id.nav_skills));
        assertEquals(Destination.CONTACT, Destination.fromMenuId(R.id.nav_contact));
        assertNull(Destination.fromMenuId(9999));
    }

    @Test
    public void onlyFiveDestinationsUseTheBottomNavigation() {
        int primaryCount = 0;
        for (Destination destination : Destination.values()) {
            if (destination.isPrimary()) {
                primaryCount++;
            }
        }
        assertEquals(5, primaryCount);
    }

    @Test
    public void secondaryDestinationsHaveNoMenuItem() {
        assertFalse(Destination.EXPERIENCE.isPrimary());
        assertFalse(Destination.SERVICES.isPrimary());
        assertFalse(Destination.APPROACH.isPrimary());
        assertFalse(Destination.TESTIMONIALS.isPrimary());
        assertEquals(0, Destination.EXPERIENCE.getMenuId());
    }

    @Test
    public void projectHidesEmptyOptionalFields() {
        Project project = new Project(1L, "Example", "Category", "Summary", "",
                "Client work", "", "", false, false, false,
                "Overview", "Problem", "Approach", "", "");
        assertFalse(project.hasRole());
        assertFalse(project.hasOrganization());
        assertFalse(project.hasMarket());
        assertFalse(project.hasDetailNote());
        assertFalse(project.hasLinkKey());
        assertNotNull(project.getTags());
        assertTrue(project.getTags().isEmpty());
    }

    @Test
    public void contactChannelsKnowWhenTheyAreActionable() {
        ContactChannel email = new ContactChannel(1L, ContactChannel.TYPE_EMAIL, "Email",
                "someone@example.com", "", 0);
        ContactChannel location = new ContactChannel(2L, ContactChannel.TYPE_LOCATION, "Location",
                "Somewhere", "", 0);
        ContactChannel profile = new ContactChannel(3L, ContactChannel.TYPE_PROFILE, "GitHub",
                "@handle", "link_github_profile", 0);

        assertTrue(email.isActionable());
        assertTrue(email.isEmail());
        assertFalse(location.isActionable());
        assertTrue(profile.isActionable());
        assertFalse(profile.isEmail());
    }
}
