package com.bilal.portfolio.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bilal.portfolio.models.Experience;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data access for the professional timeline.
 */
public class ExperienceDao {

    private final PortfolioDatabase database;

    public ExperienceDao(PortfolioDatabase database) {
        this.database = database;
    }

    public List<Experience> findExperiences() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<Experience> experiences = new ArrayList<>();

        Cursor cursor = db.query(PortfolioContract.TABLE_EXPERIENCES, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                experiences.add(new Experience(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EXPERIENCE_ROLE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EXPERIENCE_ORGANIZATION),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EXPERIENCE_PERIOD),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EXPERIENCE_SUMMARY),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_EXPERIENCE_FOCUS)));
            }
        } finally {
            cursor.close();
        }

        if (experiences.isEmpty()) {
            return experiences;
        }

        Map<Long, List<String>> contributions = loadChildValues(db,
                PortfolioContract.TABLE_EXPERIENCE_HIGHLIGHTS,
                PortfolioContract.COLUMN_HIGHLIGHT);
        Map<Long, List<String>> technologies = loadChildValues(db,
                PortfolioContract.TABLE_EXPERIENCE_TECH,
                PortfolioContract.COLUMN_SKILL_NAME);

        for (Experience experience : experiences) {
            experience.setContributions(contributions.get(experience.getId()));
            experience.setTechnologies(technologies.get(experience.getId()));
        }
        return experiences;
    }

    private Map<Long, List<String>> loadChildValues(SQLiteDatabase db, String table,
                                                    String valueColumn) {
        Map<Long, List<String>> result = new HashMap<>();
        Cursor cursor = db.query(table, null, null, null, null, null,
                PortfolioContract.COLUMN_EXPERIENCE_ID + " ASC, "
                        + PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                long parentId = cursor.getLong(cursor.getColumnIndexOrThrow(
                        PortfolioContract.COLUMN_EXPERIENCE_ID));
                String value = ProjectDao.getString(cursor, valueColumn);
                List<String> values = result.get(parentId);
                if (values == null) {
                    values = new ArrayList<>();
                    result.put(parentId, values);
                }
                values.add(value);
            }
        } finally {
            cursor.close();
        }
        return result;
    }
}
