package com.bilal.portfolio.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.ContactChannel;

/**
 * Seeds the local database with the portfolio content.
 *
 * <p>All copy lives in {@code res/values/strings.xml}; the seeder only maps
 * those resources into the schema, so wording is edited in one place and the
 * database stays a faithful mirror of the portfolio content.</p>
 */
final class PortfolioSeeder {

    private PortfolioSeeder() {
    }

    static void seed(Context context, SQLiteDatabase db) {
        db.beginTransaction();
        try {
            seedProfile(context, db);
            seedQuickFacts(context, db);
            seedValues(context, db);
            seedEducation(context, db);
            seedApproach(context, db);
            seedProjects(context, db);
            seedSkillGroups(context, db);
            seedExperiences(context, db);
            seedServices(context, db);
            seedTestimonials(context, db);
            seedContactChannels(context, db);
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    // ------------------------------------------------------------------ profile

    private static void seedProfile(Context context, SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_PROFILE_NAME, context.getString(R.string.profile_name));
        values.put(PortfolioContract.COLUMN_PROFILE_INITIALS, context.getString(R.string.profile_initials));
        values.put(PortfolioContract.COLUMN_PROFILE_HEADLINE, context.getString(R.string.profile_headline));
        values.put(PortfolioContract.COLUMN_PROFILE_INTRO, context.getString(R.string.profile_intro));
        values.put(PortfolioContract.COLUMN_PROFILE_HERO_LINE, context.getString(R.string.profile_hero_line));
        values.put(PortfolioContract.COLUMN_PROFILE_AVAILABILITY, context.getString(R.string.profile_availability));
        values.put(PortfolioContract.COLUMN_PROFILE_LOCATION, context.getString(R.string.profile_location));
        values.put(PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE, context.getString(R.string.profile_working_preference));
        values.put(PortfolioContract.COLUMN_PROFILE_EMAIL, context.getString(R.string.profile_email));
        values.put(PortfolioContract.COLUMN_PROFILE_PHONE, context.getString(R.string.profile_phone));
        db.insert(PortfolioContract.TABLE_PROFILE, null, values);
    }

    private static void seedQuickFacts(Context context, SQLiteDatabase db) {
        insertFact(db, context.getString(R.string.home_fact_years_value),
                context.getString(R.string.home_fact_years_label), 0);
        insertFact(db, context.getString(R.string.home_fact_projects_value),
                context.getString(R.string.home_fact_projects_label), 1);
        insertFact(db, context.getString(R.string.home_fact_clients_value),
                context.getString(R.string.home_fact_clients_label), 2);
    }

    private static void insertFact(SQLiteDatabase db, String value, String label, int position) {        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_FACT_VALUE, value);
        values.put(PortfolioContract.COLUMN_FACT_LABEL, label);
        values.put(PortfolioContract.COLUMN_POSITION, position);
        db.insert(PortfolioContract.TABLE_QUICK_FACTS, null, values);
    }

    private static void seedValues(Context context, SQLiteDatabase db) {
        insertValue(context, db, R.string.about_value_architecture, 0);
        insertValue(context, db, R.string.about_value_database, 1);
        insertValue(context, db, R.string.about_value_communication, 2);
        insertValue(context, db, R.string.about_value_problems, 3);
    }

    private static void insertValue(Context context, SQLiteDatabase db, int labelRes, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_VALUE_LABEL, context.getString(labelRes));
        values.put(PortfolioContract.COLUMN_POSITION, position);
        db.insert(PortfolioContract.TABLE_VALUES, null, values);
    }

    private static void seedEducation(Context context, SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_EDUCATION_DEGREE, context.getString(R.string.about_education_degree));
        values.put(PortfolioContract.COLUMN_EDUCATION_INSTITUTION, context.getString(R.string.about_education_institution));
        values.put(PortfolioContract.COLUMN_POSITION, 0);
        db.insert(PortfolioContract.TABLE_EDUCATION, null, values);
    }

    private static void seedApproach(Context context, SQLiteDatabase db) {
        insertPrinciple(db, 1, context.getString(R.string.approach_1_title),
                context.getString(R.string.approach_1_body), 0);
        insertPrinciple(db, 2, context.getString(R.string.approach_2_title),
                context.getString(R.string.approach_2_body), 1);
        insertPrinciple(db, 3, context.getString(R.string.approach_3_title),
                context.getString(R.string.approach_3_body), 2);
        insertPrinciple(db, 4, context.getString(R.string.approach_4_title),
                context.getString(R.string.approach_4_body), 3);
        insertPrinciple(db, 5, context.getString(R.string.approach_5_title),
                context.getString(R.string.approach_5_body), 4);
        insertPrinciple(db, 6, context.getString(R.string.approach_6_title),
                context.getString(R.string.approach_6_body), 5);
    }

    private static void insertPrinciple(SQLiteDatabase db, int number, String title,
                                        String description, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_APPROACH_NUMBER, number);
        values.put(PortfolioContract.COLUMN_APPROACH_TITLE, title);
        values.put(PortfolioContract.COLUMN_APPROACH_DESCRIPTION, description);
        values.put(PortfolioContract.COLUMN_POSITION, position);
        db.insert(PortfolioContract.TABLE_APPROACH, null, values);
    }

    // ----------------------------------------------------------------- projects

    private static void seedProjects(Context context, SQLiteDatabase db) {
        ProjectSeed visitorGhost = new ProjectSeed()
                .name(R.string.project_visitor_ghost_name)
                .category(R.string.project_visitor_ghost_category)
                .summary(R.string.project_visitor_ghost_summary)
                .role(R.string.project_visitor_ghost_role)
                .engagement(R.string.project_visitor_ghost_engagement)
                .organization(R.string.project_visitor_ghost_organization)
                .overview(R.string.project_visitor_ghost_overview)
                .problem(R.string.project_visitor_ghost_problem)
                .approach(R.string.project_visitor_ghost_approach)
                .detailNote(R.string.detail_private_note)
                .tags(R.string.project_visitor_ghost_stack_1, R.string.project_visitor_ghost_stack_2,
                        R.string.project_visitor_ghost_stack_3, R.string.project_visitor_ghost_stack_4,
                        R.string.project_visitor_ghost_stack_5, R.string.project_visitor_ghost_stack_6)
                .highlights(R.string.project_visitor_ghost_h1, R.string.project_visitor_ghost_h2,
                        R.string.project_visitor_ghost_h3, R.string.project_visitor_ghost_h4,
                        R.string.project_visitor_ghost_h5, R.string.project_visitor_ghost_h6)
                .filters(PortfolioContract.FILTER_SAAS, PortfolioContract.FILTER_AI_ML)
                .privateProject(true)
                .featured(true)
                .position(1);
        insertProject(context, db, visitorGhost);

        ProjectSeed partsFinder = new ProjectSeed()
                .name(R.string.project_partsfinder_name)
                .category(R.string.project_partsfinder_category)
                .summary(R.string.project_partsfinder_summary)
                .role(R.string.project_partsfinder_role)
                .engagement(R.string.project_partsfinder_engagement)
                .market(R.string.project_partsfinder_market)
                .overview(R.string.project_partsfinder_overview)
                .problem(R.string.project_partsfinder_problem)
                .approach(R.string.project_partsfinder_approach)
                .tags(R.string.project_partsfinder_stack_1, R.string.project_partsfinder_stack_2,
                        R.string.project_partsfinder_stack_3, R.string.project_partsfinder_stack_4,
                        R.string.project_partsfinder_stack_5, R.string.project_partsfinder_stack_6,
                        R.string.project_partsfinder_stack_7)
                .highlights(R.string.project_partsfinder_h1, R.string.project_partsfinder_h2,
                        R.string.project_partsfinder_h3, R.string.project_partsfinder_h4)
                .filters(PortfolioContract.FILTER_CLIENT_WORK)
                .featured(true)
                .position(2);
        insertProject(context, db, partsFinder);

        ProjectSeed cashPot = new ProjectSeed()
                .name(R.string.project_cashpot_name)
                .category(R.string.project_cashpot_category)
                .summary(R.string.project_cashpot_summary)
                .role(R.string.project_cashpot_role)
                .engagement(R.string.project_cashpot_engagement)
                .overview(R.string.project_cashpot_overview)
                .problem(R.string.project_cashpot_problem)
                .approach(R.string.project_cashpot_approach)
                .tags(R.string.project_cashpot_stack_1, R.string.project_cashpot_stack_2,
                        R.string.project_cashpot_stack_3, R.string.project_cashpot_stack_4,
                        R.string.project_cashpot_stack_5)
                .highlights(R.string.project_cashpot_h1, R.string.project_cashpot_h2,
                        R.string.project_cashpot_h3, R.string.project_cashpot_h4,
                        R.string.project_cashpot_h5, R.string.project_cashpot_h6)
                .filters(PortfolioContract.FILTER_CLIENT_WORK, PortfolioContract.FILTER_SAAS)
                .position(3);
        insertProject(context, db, cashPot);

        ProjectSeed stockPilot = new ProjectSeed()
                .name(R.string.project_stockpilot_name)
                .category(R.string.project_stockpilot_category)
                .summary(R.string.project_stockpilot_summary)
                .engagement(R.string.project_stockpilot_engagement)
                .overview(R.string.project_stockpilot_overview)
                .problem(R.string.project_stockpilot_problem)
                .approach(R.string.project_stockpilot_approach)
                .tags(R.string.project_stockpilot_stack_1, R.string.project_stockpilot_stack_2,
                        R.string.project_stockpilot_stack_3, R.string.project_stockpilot_stack_4)
                .highlights(R.string.project_stockpilot_h1, R.string.project_stockpilot_h2,
                        R.string.project_stockpilot_h3, R.string.project_stockpilot_h4,
                        R.string.project_stockpilot_h5)
                .filters(PortfolioContract.FILTER_BUSINESS_SYSTEMS)
                .position(4);
        insertProject(context, db, stockPilot);

        ProjectSeed livestock = new ProjectSeed()
                .name(R.string.project_livestock_name)
                .summary(R.string.project_livestock_summary)
                .overview(R.string.project_livestock_overview)
                .highlights(R.string.project_livestock_h1, R.string.project_livestock_h2)
                .compact(true)
                .featured(true)
                .position(5);
        insertProject(context, db, livestock);

        ProjectSeed zameenDesk = new ProjectSeed()
                .name(R.string.project_zameendesk_name)
                .category(R.string.project_zameendesk_category)
                .summary(R.string.project_zameendesk_summary)
                .engagement(R.string.project_zameendesk_engagement)
                .overview(R.string.project_zameendesk_overview)
                .problem(R.string.project_zameendesk_problem)
                .approach(R.string.project_zameendesk_approach)
                .highlights(R.string.project_zameendesk_h1, R.string.project_zameendesk_h2,
                        R.string.project_zameendesk_h3)
                .filters(PortfolioContract.FILTER_BUSINESS_SYSTEMS)
                .compact(true)
                .position(6);
        insertProject(context, db, zameenDesk);

        ProjectSeed devBlogs = new ProjectSeed()
                .name(R.string.project_devblogs_name)
                .category(R.string.project_devblogs_category)
                .summary(R.string.project_devblogs_summary)
                .engagement(R.string.project_devblogs_engagement)
                .overview(R.string.project_devblogs_overview)
                .problem(R.string.project_devblogs_problem)
                .approach(R.string.project_devblogs_approach)
                .highlights(R.string.project_devblogs_h1, R.string.project_devblogs_h2,
                        R.string.project_devblogs_h3)
                .filters(PortfolioContract.FILTER_SAAS)
                .compact(true)
                .position(7);
        insertProject(context, db, devBlogs);

        ProjectSeed mediaVault = new ProjectSeed()
                .name(R.string.project_mediavault_name)
                .category(R.string.project_mediavault_category)
                .summary(R.string.project_mediavault_summary)
                .engagement(R.string.project_mediavault_engagement)
                .overview(R.string.project_mediavault_overview)
                .problem(R.string.project_mediavault_problem)
                .approach(R.string.project_mediavault_approach)
                .tags(R.string.project_mediavault_stack_1, R.string.project_mediavault_stack_2,
                        R.string.project_mediavault_stack_3)
                .highlights(R.string.project_mediavault_h1, R.string.project_mediavault_h2,
                        R.string.project_mediavault_h3)
                .filters(PortfolioContract.FILTER_SAAS)
                .compact(true)
                .position(8);
        insertProject(context, db, mediaVault);

        ProjectSeed plantRecognition = new ProjectSeed()
                .name(R.string.project_plantrecognition_name)
                .category(R.string.project_plantrecognition_category)
                .summary(R.string.project_plantrecognition_summary)
                .engagement(R.string.project_plantrecognition_engagement)
                .overview(R.string.project_plantrecognition_overview)
                .problem(R.string.project_plantrecognition_problem)
                .approach(R.string.project_plantrecognition_approach)
                .tags(R.string.project_plantrecognition_stack_1, R.string.project_plantrecognition_stack_2)
                .highlights(R.string.project_plantrecognition_h1, R.string.project_plantrecognition_h2,
                        R.string.project_plantrecognition_h3)
                .filters(PortfolioContract.FILTER_AI_ML)
                .compact(true)
                .position(9);
        insertProject(context, db, plantRecognition);

        ProjectSeed rootMd = new ProjectSeed()
                .name(R.string.project_rootmd_name)
                .category(R.string.project_rootmd_category)
                .summary(R.string.project_rootmd_summary)
                .engagement(R.string.project_rootmd_engagement)
                .market(R.string.project_rootmd_market)
                .overview(R.string.project_rootmd_overview)
                .problem(R.string.project_rootmd_problem)
                .approach(R.string.project_rootmd_approach)
                .highlights(R.string.project_rootmd_h1, R.string.project_rootmd_h2)
                .filters(PortfolioContract.FILTER_CLIENT_WORK)
                .compact(true)
                .position(10);
        insertProject(context, db, rootMd);
    }

    private static void insertProject(Context context, SQLiteDatabase db, ProjectSeed seed) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_PROJECT_NAME, text(context, seed.name));
        values.put(PortfolioContract.COLUMN_PROJECT_CATEGORY, text(context, seed.category));
        values.put(PortfolioContract.COLUMN_PROJECT_SUMMARY, text(context, seed.summary));
        values.put(PortfolioContract.COLUMN_PROJECT_ROLE, text(context, seed.role));
        values.put(PortfolioContract.COLUMN_PROJECT_ENGAGEMENT, text(context, seed.engagement));
        values.put(PortfolioContract.COLUMN_PROJECT_ORGANIZATION, text(context, seed.organization));
        values.put(PortfolioContract.COLUMN_PROJECT_MARKET, text(context, seed.market));
        values.put(PortfolioContract.COLUMN_PROJECT_PRIVATE, seed.isPrivate ? 1 : 0);
        values.put(PortfolioContract.COLUMN_PROJECT_FEATURED, seed.isFeatured ? 1 : 0);
        values.put(PortfolioContract.COLUMN_PROJECT_COMPACT, seed.isCompact ? 1 : 0);
        values.put(PortfolioContract.COLUMN_PROJECT_OVERVIEW, text(context, seed.overview));
        values.put(PortfolioContract.COLUMN_PROJECT_PROBLEM, text(context, seed.problem));
        values.put(PortfolioContract.COLUMN_PROJECT_APPROACH, text(context, seed.approach));
        values.put(PortfolioContract.COLUMN_PROJECT_DETAIL_NOTE, text(context, seed.detailNote));
        values.put(PortfolioContract.COLUMN_PROJECT_LINK_KEY, seed.linkKey);
        values.put(PortfolioContract.COLUMN_POSITION, seed.position);

        long projectId = db.insert(PortfolioContract.TABLE_PROJECTS, null, values);
        if (projectId == -1) {
            return;
        }

        int childPosition = 0;
        for (int tagRes : seed.tags) {
            ContentValues tag = new ContentValues();
            tag.put(PortfolioContract.COLUMN_PROJECT_ID, projectId);
            tag.put(PortfolioContract.COLUMN_TAG, text(context, tagRes));
            tag.put(PortfolioContract.COLUMN_POSITION, childPosition++);
            db.insert(PortfolioContract.TABLE_PROJECT_TAGS, null, tag);
        }

        childPosition = 0;
        for (int highlightRes : seed.highlights) {
            ContentValues highlight = new ContentValues();
            highlight.put(PortfolioContract.COLUMN_PROJECT_ID, projectId);
            highlight.put(PortfolioContract.COLUMN_HIGHLIGHT, text(context, highlightRes));
            highlight.put(PortfolioContract.COLUMN_POSITION, childPosition++);
            db.insert(PortfolioContract.TABLE_PROJECT_HIGHLIGHTS, null, highlight);
        }

        childPosition = 0;
        for (String filter : seed.filters) {
            ContentValues filterValue = new ContentValues();
            filterValue.put(PortfolioContract.COLUMN_PROJECT_ID, projectId);
            filterValue.put(PortfolioContract.COLUMN_FILTER_KEY, filter);
            filterValue.put(PortfolioContract.COLUMN_POSITION, childPosition++);
            db.insert(PortfolioContract.TABLE_PROJECT_FILTERS, null, filterValue);
        }
    }

    // ------------------------------------------------------------------- skills

    private static void seedSkillGroups(Context context, SQLiteDatabase db) {
        insertSkillGroup(context, db, R.string.skills_group_backend, R.string.skills_backend_desc,
                new int[]{R.string.skill_backend_1, R.string.skill_backend_2, R.string.skill_backend_3,
                        R.string.skill_backend_4, R.string.skill_backend_5, R.string.skill_backend_6,
                        R.string.skill_backend_7}, 0);
        insertSkillGroup(context, db, R.string.skills_group_ai, R.string.skills_ai_desc,
                new int[]{R.string.skill_ai_1, R.string.skill_ai_2, R.string.skill_ai_3,
                        R.string.skill_ai_4, R.string.skill_ai_5, R.string.skill_ai_6}, 1);
        insertSkillGroup(context, db, R.string.skills_group_frontend, R.string.skills_frontend_desc,
                new int[]{R.string.skill_frontend_1, R.string.skill_frontend_2, R.string.skill_frontend_3,
                        R.string.skill_frontend_4, R.string.skill_frontend_5}, 2);
        insertSkillGroup(context, db, R.string.skills_group_data, R.string.skills_data_desc,
                new int[]{R.string.skill_data_1, R.string.skill_data_2, R.string.skill_data_3,
                        R.string.skill_data_4, R.string.skill_data_5}, 3);
        insertSkillGroup(context, db, R.string.skills_group_tools, R.string.skills_tools_desc,
                new int[]{R.string.skill_tools_1, R.string.skill_tools_2, R.string.skill_tools_3,
                        R.string.skill_tools_4, R.string.skill_tools_5, R.string.skill_tools_6,
                        R.string.skill_tools_7}, 4);
    }

    private static void insertSkillGroup(Context context, SQLiteDatabase db, int titleRes,
                                         int descriptionRes, int[] skillRes, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_GROUP_TITLE, context.getString(titleRes));
        values.put(PortfolioContract.COLUMN_GROUP_DESCRIPTION, context.getString(descriptionRes));
        values.put(PortfolioContract.COLUMN_POSITION, position);
        long groupId = db.insert(PortfolioContract.TABLE_SKILL_GROUPS, null, values);
        if (groupId == -1) {
            return;
        }
        int skillPosition = 0;
        for (int skillResId : skillRes) {
            ContentValues skill = new ContentValues();
            skill.put(PortfolioContract.COLUMN_GROUP_ID, groupId);
            skill.put(PortfolioContract.COLUMN_SKILL_NAME, context.getString(skillResId));
            skill.put(PortfolioContract.COLUMN_POSITION, skillPosition++);
            db.insert(PortfolioContract.TABLE_SKILLS, null, skill);
        }
    }

    // --------------------------------------------------------------- experience

    private static void seedExperiences(Context context, SQLiteDatabase db) {
        insertExperience(context, db,
                R.string.experience_independent_role, 0,
                R.string.experience_independent_period,
                R.string.experience_independent_summary,
                R.string.experience_independent_focus,
                new int[]{R.string.experience_independent_c1, R.string.experience_independent_c2,
                        R.string.experience_independent_c3, R.string.experience_independent_c4,
                        R.string.experience_independent_c5, R.string.experience_independent_c6},
                new int[]{R.string.experience_independent_t1, R.string.experience_independent_t2,
                        R.string.experience_independent_t3, R.string.experience_independent_t4,
                        R.string.experience_independent_t5, R.string.experience_independent_t6,
                        R.string.experience_independent_t7, R.string.experience_independent_t8});

        insertExperience(context, db,
                R.string.experience_bixosoft_role, R.string.experience_bixosoft_org,
                R.string.experience_bixosoft_period,
                R.string.experience_bixosoft_summary,
                R.string.experience_bixosoft_focus,
                new int[]{R.string.experience_bixosoft_c1, R.string.experience_bixosoft_c2,
                        R.string.experience_bixosoft_c3, R.string.experience_bixosoft_c4,
                        R.string.experience_bixosoft_c5, R.string.experience_bixosoft_c6,
                        R.string.experience_bixosoft_c7, R.string.experience_bixosoft_c8},
                new int[]{R.string.experience_bixosoft_t1, R.string.experience_bixosoft_t2,
                        R.string.experience_bixosoft_t3, R.string.experience_bixosoft_t4,
                        R.string.experience_bixosoft_t5, R.string.experience_bixosoft_t6});
    }

    private static void insertExperience(Context context, SQLiteDatabase db, int roleRes,
                                         int organizationRes, int periodRes, int summaryRes,
                                         int focusRes, int[] contributionRes, int[] technologyRes) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_EXPERIENCE_ROLE, text(context, roleRes));
        values.put(PortfolioContract.COLUMN_EXPERIENCE_ORGANIZATION, text(context, organizationRes));
        values.put(PortfolioContract.COLUMN_EXPERIENCE_PERIOD, text(context, periodRes));
        values.put(PortfolioContract.COLUMN_EXPERIENCE_SUMMARY, text(context, summaryRes));
        values.put(PortfolioContract.COLUMN_EXPERIENCE_FOCUS, text(context, focusRes));
        values.put(PortfolioContract.COLUMN_POSITION, 0);
        long experienceId = db.insert(PortfolioContract.TABLE_EXPERIENCES, null, values);
        if (experienceId == -1) {
            return;
        }

        int position = 0;
        for (int contributionResId : contributionRes) {
            ContentValues contribution = new ContentValues();
            contribution.put(PortfolioContract.COLUMN_EXPERIENCE_ID, experienceId);
            contribution.put(PortfolioContract.COLUMN_HIGHLIGHT, text(context, contributionResId));
            contribution.put(PortfolioContract.COLUMN_POSITION, position++);
            db.insert(PortfolioContract.TABLE_EXPERIENCE_HIGHLIGHTS, null, contribution);
        }

        position = 0;
        for (int technologyResId : technologyRes) {
            ContentValues technology = new ContentValues();
            technology.put(PortfolioContract.COLUMN_EXPERIENCE_ID, experienceId);
            technology.put(PortfolioContract.COLUMN_SKILL_NAME, text(context, technologyResId));
            technology.put(PortfolioContract.COLUMN_POSITION, position++);
            db.insert(PortfolioContract.TABLE_EXPERIENCE_TECH, null, technology);
        }
    }

    // ---------------------------------------------------------------- services

    private static void seedServices(Context context, SQLiteDatabase db) {
        insertService(context, db, R.string.services_1_title, R.string.services_1_summary,
                new int[]{R.string.services_1_d1, R.string.services_1_d2, R.string.services_1_d3,
                        R.string.services_1_d4, R.string.services_1_d5}, 0);
        insertService(context, db, R.string.services_2_title, R.string.services_2_summary,
                new int[]{R.string.services_2_d1, R.string.services_2_d2, R.string.services_2_d3,
                        R.string.services_2_d4, R.string.services_2_d5}, 1);
        insertService(context, db, R.string.services_3_title, R.string.services_3_summary,
                new int[]{R.string.services_3_d1, R.string.services_3_d2, R.string.services_3_d3,
                        R.string.services_3_d4, R.string.services_3_d5}, 2);
        insertService(context, db, R.string.services_4_title, R.string.services_4_summary,
                new int[]{R.string.services_4_d1, R.string.services_4_d2, R.string.services_4_d3,
                        R.string.services_4_d4, R.string.services_4_d5}, 3);
        insertService(context, db, R.string.services_5_title, R.string.services_5_summary,
                new int[]{R.string.services_5_d1, R.string.services_5_d2, R.string.services_5_d3,
                        R.string.services_5_d4}, 4);
        insertService(context, db, R.string.services_6_title, R.string.services_6_summary,
                new int[]{R.string.services_6_d1, R.string.services_6_d2, R.string.services_6_d3,
                        R.string.services_6_d4}, 5);
        insertService(context, db, R.string.services_7_title, R.string.services_7_summary,
                new int[]{R.string.services_7_d1, R.string.services_7_d2, R.string.services_7_d3,
                        R.string.services_7_d4, R.string.services_7_d5}, 6);
    }

    private static void insertService(Context context, SQLiteDatabase db, int titleRes,
                                      int summaryRes, int[] deliverableRes, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_SERVICE_TITLE, context.getString(titleRes));
        values.put(PortfolioContract.COLUMN_SERVICE_SUMMARY, context.getString(summaryRes));
        values.put(PortfolioContract.COLUMN_POSITION, position);
        long serviceId = db.insert(PortfolioContract.TABLE_SERVICES, null, values);
        if (serviceId == -1) {
            return;
        }
        int itemPosition = 0;
        for (int deliverableResId : deliverableRes) {
            ContentValues deliverable = new ContentValues();
            deliverable.put(PortfolioContract.COLUMN_SERVICE_ID, serviceId);
            deliverable.put(PortfolioContract.COLUMN_DELIVERABLE, text(context, deliverableResId));
            deliverable.put(PortfolioContract.COLUMN_POSITION, itemPosition++);
            db.insert(PortfolioContract.TABLE_SERVICE_DELIVERABLES, null, deliverable);
        }
    }

    // ------------------------------------------------------------ testimonials

    private static void seedTestimonials(Context context, SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_NAME, context.getString(R.string.testimonial_1_name));
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_ROLE, context.getString(R.string.testimonial_1_role));
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_PROJECT, context.getString(R.string.testimonial_1_project));
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_RATING, context.getString(R.string.testimonial_1_rating));
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_QUOTE, context.getString(R.string.testimonial_1_quote));
        values.put(PortfolioContract.COLUMN_TESTIMONIAL_RELATED, context.getString(R.string.testimonial_1_related));
        values.put(PortfolioContract.COLUMN_POSITION, 0);
        db.insert(PortfolioContract.TABLE_TESTIMONIALS, null, values);
    }

    // ----------------------------------------------------------------- contact

    private static void seedContactChannels(Context context, SQLiteDatabase db) {
        insertChannel(context, db, ContactChannel.TYPE_EMAIL,
                R.string.contact_channel_email, R.string.profile_email, "", R.drawable.ic_mail, 0);
        insertChannel(context, db, ContactChannel.TYPE_WHATSAPP,
                R.string.contact_channel_phone, R.string.profile_phone, "link_whatsapp",
                R.drawable.ic_phone, 1);
        insertChannel(context, db, ContactChannel.TYPE_LOCATION,
                R.string.contact_channel_location, R.string.profile_location, "",
                R.drawable.ic_location, 2);
        insertChannel(context, db, ContactChannel.TYPE_REMOTE,
                R.string.contact_channel_remote, R.string.profile_working_preference, "",
                R.drawable.ic_public, 3);
        insertChannel(context, db, ContactChannel.TYPE_PROFILE,
                R.string.contact_channel_linkedin, R.string.contact_channel_value_linkedin,
                "link_linkedin_profile", R.drawable.ic_work, 4);
        insertChannel(context, db, ContactChannel.TYPE_PROFILE,
                R.string.contact_channel_github, R.string.contact_channel_value_github,
                "link_github_profile", R.drawable.ic_code, 5);
        insertChannel(context, db, ContactChannel.TYPE_PROFILE,
                R.string.contact_channel_instagram, R.string.contact_channel_value_instagram,
                "link_instagram_profile", R.drawable.ic_camera, 6);
        insertChannel(context, db, ContactChannel.TYPE_PROFILE,
                R.string.contact_channel_website, R.string.contact_channel_value_website,
                "link_portfolio_site", R.drawable.ic_language, 7);
        insertChannel(context, db, ContactChannel.TYPE_PROFILE,
                R.string.contact_channel_x, R.string.contact_channel_value_x,
                "link_x_profile", R.drawable.ic_at, 8);
    }

    private static void insertChannel(Context context, SQLiteDatabase db, String type, int labelRes,
                                      int valueRes, String linkKey, int iconRes, int position) {
        ContentValues values = new ContentValues();
        values.put(PortfolioContract.COLUMN_CHANNEL_TYPE, type);
        values.put(PortfolioContract.COLUMN_CHANNEL_LABEL, context.getString(labelRes));
        values.put(PortfolioContract.COLUMN_CHANNEL_VALUE, context.getString(valueRes));
        values.put(PortfolioContract.COLUMN_CHANNEL_LINK_KEY, linkKey);
        values.put(PortfolioContract.COLUMN_CHANNEL_ICON, iconRes);
        values.put(PortfolioContract.COLUMN_POSITION, position);
        db.insert(PortfolioContract.TABLE_CONTACT_CHANNELS, null, values);
    }

    // ----------------------------------------------------------------- helpers

    private static String text(Context context, int stringRes) {
        if (stringRes == 0) {
            return "";
        }
        return context.getString(stringRes);
    }

    /**
     * Compact description of a project row, resolved from string resources
     * when the seed runs.
     */
    private static final class ProjectSeed {
        int name;
        int category;
        int summary;
        int role;
        int engagement;
        int organization;
        int market;
        int overview;
        int problem;
        int approach;
        int detailNote;
        String linkKey = "";
        boolean isPrivate;
        boolean isFeatured;
        boolean isCompact;
        int position;
        int[] tags = new int[0];
        int[] highlights = new int[0];
        String[] filters = new String[0];

        ProjectSeed name(int value) {
            name = value;
            return this;
        }

        ProjectSeed category(int value) {
            category = value;
            return this;
        }

        ProjectSeed summary(int value) {
            summary = value;
            return this;
        }

        ProjectSeed role(int value) {
            role = value;
            return this;
        }

        ProjectSeed engagement(int value) {
            engagement = value;
            return this;
        }

        ProjectSeed organization(int value) {
            organization = value;
            return this;
        }

        ProjectSeed market(int value) {
            market = value;
            return this;
        }

        ProjectSeed overview(int value) {
            overview = value;
            return this;
        }

        ProjectSeed problem(int value) {
            problem = value;
            return this;
        }

        ProjectSeed approach(int value) {
            approach = value;
            return this;
        }

        ProjectSeed detailNote(int value) {
            detailNote = value;
            return this;
        }

        ProjectSeed linkKey(String value) {
            linkKey = value;
            return this;
        }

        ProjectSeed privateProject(boolean value) {
            isPrivate = value;
            return this;
        }

        ProjectSeed featured(boolean value) {
            isFeatured = value;
            return this;
        }

        ProjectSeed compact(boolean value) {
            isCompact = value;
            return this;
        }

        ProjectSeed position(int value) {
            position = value;
            return this;
        }

        ProjectSeed tags(int... values) {
            tags = values;
            return this;
        }

        ProjectSeed highlights(int... values) {
            highlights = values;
            return this;
        }

        ProjectSeed filters(String... values) {
            filters = values;
            return this;
        }
    }
}
