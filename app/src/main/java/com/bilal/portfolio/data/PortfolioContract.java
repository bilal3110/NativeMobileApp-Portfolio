package com.bilal.portfolio.data;

/**
 * Central description of the local portfolio database schema.
 *
 * <p>Every table maps to one content area of the portfolio so that the UI
 * never hardcodes data and the repository stays the only place that knows
 * about SQLite.</p>
 */
public final class PortfolioContract {

    private PortfolioContract() {
    }

    // ============================== Table names ==============================

    public static final String TABLE_PROFILE = "profile";
    public static final String TABLE_QUICK_FACTS = "quick_facts";
    public static final String TABLE_VALUES = "professional_values";
    public static final String TABLE_EDUCATION = "education";
    public static final String TABLE_APPROACH = "approach_principles";
    public static final String TABLE_PROJECTS = "projects";
    public static final String TABLE_PROJECT_TAGS = "project_tags";
    public static final String TABLE_PROJECT_HIGHLIGHTS = "project_highlights";
    public static final String TABLE_PROJECT_FILTERS = "project_filters";
    public static final String TABLE_SKILL_GROUPS = "skill_groups";
    public static final String TABLE_SKILLS = "skills";
    public static final String TABLE_EXPERIENCES = "experiences";
    public static final String TABLE_EXPERIENCE_HIGHLIGHTS = "experience_highlights";
    public static final String TABLE_EXPERIENCE_TECH = "experience_technologies";
    public static final String TABLE_SERVICES = "services";
    public static final String TABLE_SERVICE_DELIVERABLES = "service_deliverables";
    public static final String TABLE_TESTIMONIALS = "testimonials";
    public static final String TABLE_CONTACT_CHANNELS = "contact_channels";

    // ============================== Shared columns ==========================

    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_POSITION = "position";

    // ============================== profile =================================

    public static final String COLUMN_PROFILE_NAME = "name";
    public static final String COLUMN_PROFILE_INITIALS = "initials";
    public static final String COLUMN_PROFILE_HEADLINE = "headline";
    public static final String COLUMN_PROFILE_INTRO = "intro";
    public static final String COLUMN_PROFILE_HERO_LINE = "hero_line";
    public static final String COLUMN_PROFILE_AVAILABILITY = "availability";
    public static final String COLUMN_PROFILE_LOCATION = "location";
    public static final String COLUMN_PROFILE_WORKING_PREFERENCE = "working_preference";
    public static final String COLUMN_PROFILE_EMAIL = "email";
    public static final String COLUMN_PROFILE_PHONE = "phone";

    // ============================== quick facts =============================

    public static final String COLUMN_FACT_VALUE = "value";
    public static final String COLUMN_FACT_LABEL = "label";
    public static final String COLUMN_VALUE_LABEL = "label";

    // ============================== education ==============================

    public static final String COLUMN_EDUCATION_DEGREE = "degree";
    public static final String COLUMN_EDUCATION_INSTITUTION = "institution";

    // ============================== approach ================================

    public static final String COLUMN_APPROACH_NUMBER = "number";
    public static final String COLUMN_APPROACH_TITLE = "title";
    public static final String COLUMN_APPROACH_DESCRIPTION = "description";

    // ============================== projects ===============================

    public static final String COLUMN_PROJECT_NAME = "name";
    public static final String COLUMN_PROJECT_CATEGORY = "category";
    public static final String COLUMN_PROJECT_SUMMARY = "summary";
    public static final String COLUMN_PROJECT_ROLE = "role";
    public static final String COLUMN_PROJECT_ENGAGEMENT = "engagement";
    public static final String COLUMN_PROJECT_ORGANIZATION = "organization";
    public static final String COLUMN_PROJECT_MARKET = "market";
    public static final String COLUMN_PROJECT_PRIVATE = "is_private";
    public static final String COLUMN_PROJECT_FEATURED = "is_featured";
    public static final String COLUMN_PROJECT_COMPACT = "is_compact";
    public static final String COLUMN_PROJECT_OVERVIEW = "overview";
    public static final String COLUMN_PROJECT_PROBLEM = "problem";
    public static final String COLUMN_PROJECT_APPROACH = "approach";
    public static final String COLUMN_PROJECT_DETAIL_NOTE = "detail_note";
    public static final String COLUMN_PROJECT_LINK_KEY = "link_key";

    // ============================== project children =======================

    public static final String COLUMN_PROJECT_ID = "project_id";
    public static final String COLUMN_TAG = "tag";
    public static final String COLUMN_HIGHLIGHT = "text";
    public static final String COLUMN_FILTER_KEY = "filter_key";

    // ============================== skills =================================

    public static final String COLUMN_GROUP_TITLE = "title";
    public static final String COLUMN_GROUP_DESCRIPTION = "description";
    public static final String COLUMN_GROUP_ID = "group_id";
    public static final String COLUMN_SKILL_NAME = "name";

    // ============================== experiences ============================

    public static final String COLUMN_EXPERIENCE_ROLE = "role";
    public static final String COLUMN_EXPERIENCE_ORGANIZATION = "organization";
    public static final String COLUMN_EXPERIENCE_PERIOD = "period";
    public static final String COLUMN_EXPERIENCE_SUMMARY = "summary";
    public static final String COLUMN_EXPERIENCE_FOCUS = "focus";
    public static final String COLUMN_EXPERIENCE_ID = "experience_id";

    // ============================== services ===============================

    public static final String COLUMN_SERVICE_TITLE = "title";
    public static final String COLUMN_SERVICE_SUMMARY = "summary";
    public static final String COLUMN_SERVICE_ID = "service_id";
    public static final String COLUMN_DELIVERABLE = "text";

    // ============================== testimonials ===========================

    public static final String COLUMN_TESTIMONIAL_NAME = "name";
    public static final String COLUMN_TESTIMONIAL_ROLE = "role";
    public static final String COLUMN_TESTIMONIAL_PROJECT = "project";
    public static final String COLUMN_TESTIMONIAL_RATING = "rating";
    public static final String COLUMN_TESTIMONIAL_QUOTE = "quote";
    public static final String COLUMN_TESTIMONIAL_RELATED = "related_work";

    // ============================== contact ================================

    public static final String COLUMN_CHANNEL_TYPE = "type";
    public static final String COLUMN_CHANNEL_LABEL = "label";
    public static final String COLUMN_CHANNEL_VALUE = "value";
    public static final String COLUMN_CHANNEL_LINK_KEY = "link_key";
    public static final String COLUMN_CHANNEL_ICON = "icon_res";

    // ============================== Filter keys ============================

    /** Pseudo filter meaning "do not filter at all". */
    public static final String FILTER_ALL = "all";

    public static final String FILTER_SAAS = "saas_platforms";
    public static final String FILTER_CLIENT_WORK = "client_work";
    public static final String FILTER_BUSINESS_SYSTEMS = "business_systems";
    public static final String FILTER_AI_ML = "ai_ml";
}
