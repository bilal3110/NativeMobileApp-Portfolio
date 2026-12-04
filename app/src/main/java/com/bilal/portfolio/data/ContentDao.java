package com.bilal.portfolio.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bilal.portfolio.models.ApproachPrinciple;
import com.bilal.portfolio.models.ContactChannel;
import com.bilal.portfolio.models.EducationEntry;
import com.bilal.portfolio.models.Profile;
import com.bilal.portfolio.models.QuickFact;
import com.bilal.portfolio.models.Service;
import com.bilal.portfolio.models.Testimonial;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data access for the remaining portfolio content: identity, statistics,
 * education, working principles, services, testimonials and contact channels.
 */
public class ContentDao {

    private final PortfolioDatabase database;

    public ContentDao(PortfolioDatabase database) {
        this.database = database;
    }

    /** @return the stored profile, or {@code null} when the row is missing. */
    public Profile findProfile() {
        SQLiteDatabase db = database.getReadableDatabase();
        Cursor cursor = db.query(PortfolioContract.TABLE_PROFILE, null, null, null,
                null, null, null, "1");
        Profile profile = null;
        try {
            if (cursor.moveToFirst()) {
                profile = new Profile(
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_NAME),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_INITIALS),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_HEADLINE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_INTRO),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_HERO_LINE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_AVAILABILITY),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_LOCATION),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_WORKING_PREFERENCE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_EMAIL),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_PROFILE_PHONE));
            }
        } finally {
            cursor.close();
        }
        return profile;
    }

    public List<QuickFact> findQuickFacts() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<QuickFact> facts = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_QUICK_FACTS, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                facts.add(new QuickFact(
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_FACT_VALUE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_FACT_LABEL)));
            }
        } finally {
            cursor.close();
        }
        return facts;
    }

    public List<String> findValues() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<String> values = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_VALUES, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                values.add(ProjectDao.getString(cursor, PortfolioContract.COLUMN_VALUE_LABEL));
            }
        } finally {
            cursor.close();
        }
        return values;
    }

    public List<EducationEntry> findEducation() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<EducationEntry> entries = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_EDUCATION, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                entries.add(new EducationEntry(
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EDUCATION_DEGREE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EDUCATION_INSTITUTION)));
            }
        } finally {
            cursor.close();
        }
        return entries;
    }

    public List<ApproachPrinciple> findApproachPrinciples() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<ApproachPrinciple> principles = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_APPROACH, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                principles.add(new ApproachPrinciple(
                        ProjectDao.getInt(cursor, PortfolioContract.COLUMN_APPROACH_NUMBER),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_APPROACH_TITLE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_APPROACH_DESCRIPTION)));
            }
        } finally {
            cursor.close();
        }
        return principles;
    }

    public List<Service> findServices() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<Service> services = new ArrayList<>();

        Cursor cursor = db.query(PortfolioContract.TABLE_SERVICES, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                services.add(new Service(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_SERVICE_TITLE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_SERVICE_SUMMARY)));
            }
        } finally {
            cursor.close();
        }

        if (services.isEmpty()) {
            return services;
        }

        Map<Long, List<String>> deliverables = new HashMap<>();
        Cursor deliverableCursor = db.query(PortfolioContract.TABLE_SERVICE_DELIVERABLES,
                null, null, null, null, null,
                PortfolioContract.COLUMN_SERVICE_ID + " ASC, "
                        + PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (deliverableCursor.moveToNext()) {
                long serviceId = deliverableCursor.getLong(deliverableCursor.getColumnIndexOrThrow(
                        PortfolioContract.COLUMN_SERVICE_ID));
                String text = ProjectDao.getString(deliverableCursor,
                        PortfolioContract.COLUMN_DELIVERABLE);
                List<String> values = deliverables.get(serviceId);
                if (values == null) {
                    values = new ArrayList<>();
                    deliverables.put(serviceId, values);
                }
                values.add(text);
            }
        } finally {
            deliverableCursor.close();
        }

        for (Service service : services) {
            service.setDeliverables(deliverables.get(service.getId()));
        }
        return services;
    }

    public List<Testimonial> findTestimonials() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<Testimonial> testimonials = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_TESTIMONIALS, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                testimonials.add(new Testimonial(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_NAME),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_ROLE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_PROJECT),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_RATING),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_QUOTE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_TESTIMONIAL_RELATED)));
            }
        } finally {
            cursor.close();
        }
        return testimonials;
    }

    public List<ContactChannel> findContactChannels() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<ContactChannel> channels = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_CONTACT_CHANNELS, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                channels.add(new ContactChannel(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_TYPE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_LABEL),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_VALUE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_CHANNEL_LINK_KEY),
                        ProjectDao.getInt(cursor, PortfolioContract.COLUMN_CHANNEL_ICON)));
            }
        } finally {
            cursor.close();
        }
        return channels;
    }
}
