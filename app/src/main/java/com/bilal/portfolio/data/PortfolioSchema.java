package com.bilal.portfolio.data;

import android.database.sqlite.SQLiteDatabase;

/**
 * Creates and drops the portfolio schema.
 *
 * <p>The schema is normalised: projects, experiences, services and skill
 * groups keep their repeating children (tags, highlights, deliverables) in
 * their own tables so ordering and filtering stay predictable.</p>
 */
final class PortfolioSchema {

    private PortfolioSchema() {
    }

    static void create(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROFILE + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROFILE_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_INITIALS + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_HEADLINE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_INTRO + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_HERO_LINE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_AVAILABILITY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_LOCATION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_EMAIL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROFILE_PHONE + " TEXT NOT NULL)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_QUICK_FACTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_FACT_VALUE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_FACT_LABEL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_VALUES + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_VALUE_LABEL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_EDUCATION + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_EDUCATION_DEGREE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_EDUCATION_INSTITUTION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_APPROACH + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_APPROACH_NUMBER + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_APPROACH_TITLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_APPROACH_DESCRIPTION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_CATEGORY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_SUMMARY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_PROJECT_ROLE + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_ENGAGEMENT + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_ORGANIZATION + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_MARKET + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_PRIVATE + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_FEATURED + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_COMPACT + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_PROJECT_OVERVIEW + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_PROBLEM + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_APPROACH + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_DETAIL_NOTE + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_PROJECT_LINK_KEY + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECT_TAGS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_TAG + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_PROJECT_ID + ") REFERENCES "
                + PortfolioContract.TABLE_PROJECTS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECT_HIGHLIGHTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_HIGHLIGHT + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_PROJECT_ID + ") REFERENCES "
                + PortfolioContract.TABLE_PROJECTS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_PROJECT_FILTERS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_PROJECT_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_FILTER_KEY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_PROJECT_ID + ") REFERENCES "
                + PortfolioContract.TABLE_PROJECTS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SKILL_GROUPS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_GROUP_TITLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_GROUP_DESCRIPTION + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SKILLS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_GROUP_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_SKILL_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_GROUP_ID + ") REFERENCES "
                + PortfolioContract.TABLE_SKILL_GROUPS + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_EXPERIENCES + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_EXPERIENCE_ROLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_EXPERIENCE_ORGANIZATION + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_EXPERIENCE_PERIOD + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_EXPERIENCE_SUMMARY + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_EXPERIENCE_FOCUS + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_EXPERIENCE_HIGHLIGHTS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_EXPERIENCE_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_HIGHLIGHT + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_EXPERIENCE_ID + ") REFERENCES "
                + PortfolioContract.TABLE_EXPERIENCES + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_EXPERIENCE_TECH + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_EXPERIENCE_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_SKILL_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_EXPERIENCE_ID + ") REFERENCES "
                + PortfolioContract.TABLE_EXPERIENCES + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SERVICES + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_SERVICE_TITLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_SERVICE_SUMMARY + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_SERVICE_DELIVERABLES + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_SERVICE_ID + " INTEGER NOT NULL, "
                + PortfolioContract.COLUMN_DELIVERABLE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0, "
                + "FOREIGN KEY (" + PortfolioContract.COLUMN_SERVICE_ID + ") REFERENCES "
                + PortfolioContract.TABLE_SERVICES + "(" + PortfolioContract.COLUMN_ID
                + ") ON DELETE CASCADE)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_TESTIMONIALS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_TESTIMONIAL_NAME + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_TESTIMONIAL_ROLE + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_TESTIMONIAL_PROJECT + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_TESTIMONIAL_RATING + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_TESTIMONIAL_QUOTE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_TESTIMONIAL_RELATED + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE TABLE " + PortfolioContract.TABLE_CONTACT_CHANNELS + " ("
                + PortfolioContract.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + PortfolioContract.COLUMN_CHANNEL_TYPE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_LABEL + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_VALUE + " TEXT NOT NULL, "
                + PortfolioContract.COLUMN_CHANNEL_LINK_KEY + " TEXT NOT NULL DEFAULT '', "
                + PortfolioContract.COLUMN_CHANNEL_ICON + " INTEGER NOT NULL DEFAULT 0, "
                + PortfolioContract.COLUMN_POSITION + " INTEGER NOT NULL DEFAULT 0)");

        db.execSQL("CREATE INDEX idx_project_tags_project ON "
                + PortfolioContract.TABLE_PROJECT_TAGS + "(" + PortfolioContract.COLUMN_PROJECT_ID + ")");
        db.execSQL("CREATE INDEX idx_project_filters_project ON "
                + PortfolioContract.TABLE_PROJECT_FILTERS + "(" + PortfolioContract.COLUMN_PROJECT_ID + ")");
        db.execSQL("CREATE INDEX idx_project_filters_key ON "
                + PortfolioContract.TABLE_PROJECT_FILTERS + "(" + PortfolioContract.COLUMN_FILTER_KEY + ")");
        db.execSQL("CREATE INDEX idx_skills_group ON "
                + PortfolioContract.TABLE_SKILLS + "(" + PortfolioContract.COLUMN_GROUP_ID + ")");
    }

    static void drop(SQLiteDatabase db) {
        String[] tables = {
                PortfolioContract.TABLE_PROFILE,
                PortfolioContract.TABLE_QUICK_FACTS,
                PortfolioContract.TABLE_VALUES,
                PortfolioContract.TABLE_EDUCATION,
                PortfolioContract.TABLE_APPROACH,
                PortfolioContract.TABLE_PROJECTS,
                PortfolioContract.TABLE_PROJECT_TAGS,
                PortfolioContract.TABLE_PROJECT_HIGHLIGHTS,
                PortfolioContract.TABLE_PROJECT_FILTERS,
                PortfolioContract.TABLE_SKILL_GROUPS,
                PortfolioContract.TABLE_SKILLS,
                PortfolioContract.TABLE_EXPERIENCES,
                PortfolioContract.TABLE_EXPERIENCE_HIGHLIGHTS,
                PortfolioContract.TABLE_EXPERIENCE_TECH,
                PortfolioContract.TABLE_SERVICES,
                PortfolioContract.TABLE_SERVICE_DELIVERABLES,
                PortfolioContract.TABLE_TESTIMONIALS,
                PortfolioContract.TABLE_CONTACT_CHANNELS
        };
        for (String table : tables) {
            db.execSQL("DROP TABLE IF EXISTS " + table);
        }
    }
}
