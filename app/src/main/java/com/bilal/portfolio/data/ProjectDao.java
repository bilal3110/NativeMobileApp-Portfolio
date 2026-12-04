package com.bilal.portfolio.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bilal.portfolio.models.Project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data access for projects and their child rows (tags, highlights, filters).
 */
public class ProjectDao {

    private final PortfolioDatabase database;

    public ProjectDao(PortfolioDatabase database) {
        this.database = database;
    }

    /**
     * Loads projects for a category filter.
     *
     * @param filterKey one of the {@link PortfolioContract} filter keys, or
     *                  {@link PortfolioContract#FILTER_ALL} for everything
     * @param compact   true for the secondary "more projects" list, false for
     *                  the primary project cards
     */
    public List<Project> findProjects(String filterKey, boolean compact) {
        SQLiteDatabase db = database.getReadableDatabase();

        StringBuilder selection = new StringBuilder();
        selection.append(PortfolioContract.COLUMN_PROJECT_COMPACT).append(" = ?");
        List<String> args = new ArrayList<>();
        args.add(compact ? "1" : "0");

        if (filterKey != null && !PortfolioContract.FILTER_ALL.equals(filterKey)) {
            selection.append(" AND ").append(PortfolioContract.COLUMN_ID)
                    .append(" IN (SELECT ").append(PortfolioContract.COLUMN_PROJECT_ID)
                    .append(" FROM ").append(PortfolioContract.TABLE_PROJECT_FILTERS)
                    .append(" WHERE ").append(PortfolioContract.COLUMN_FILTER_KEY).append(" = ?)");
            args.add(filterKey);
        }

        List<Project> projects = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_PROJECTS, null,
                selection.toString(), args.toArray(new String[0]), null, null,
                PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                projects.add(readProject(cursor));
            }
        } finally {
            cursor.close();
        }

        attachChildren(db, projects);
        return projects;
    }

    /**
     * Loads the projects highlighted on the home screen.
     *
     * @return featured projects in their configured order
     */
    public List<Project> findFeaturedProjects() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<Project> projects = new ArrayList<>();
        Cursor cursor = db.query(PortfolioContract.TABLE_PROJECTS, null,
                PortfolioContract.COLUMN_PROJECT_FEATURED + " = 1", null, null, null,
                PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                projects.add(readProject(cursor));
            }
        } finally {
            cursor.close();
        }
        attachChildren(db, projects);
        return projects;
    }

    /** @return the project with the given id, or {@code null} when unknown. */    public Project findProjectById(long projectId) {
        SQLiteDatabase db = database.getReadableDatabase();
        Cursor cursor = db.query(PortfolioContract.TABLE_PROJECTS, null,
                PortfolioContract.COLUMN_ID + " = ?",
                new String[]{String.valueOf(projectId)}, null, null, null, "1");
        Project project = null;
        try {
            if (cursor.moveToFirst()) {
                project = readProject(cursor);
                List<Project> single = new ArrayList<>();
                single.add(project);
                attachChildren(db, single);
            }
        } finally {
            cursor.close();
        }
        return project;
    }

    private void attachChildren(SQLiteDatabase db, List<Project> projects) {
        if (projects.isEmpty()) {
            return;
        }
        List<Long> ids = new ArrayList<>(projects.size());
        for (Project project : projects) {
            ids.add(project.getId());
        }
        String placeholders = placeholders(ids.size());

        Map<Long, List<String>> tags = loadChildValues(db,
                PortfolioContract.TABLE_PROJECT_TAGS,
                PortfolioContract.COLUMN_TAG, placeholders, ids);
        Map<Long, List<String>> highlights = loadChildValues(db,
                PortfolioContract.TABLE_PROJECT_HIGHLIGHTS,
                PortfolioContract.COLUMN_HIGHLIGHT, placeholders, ids);
        Map<Long, List<String>> filters = loadChildValues(db,
                PortfolioContract.TABLE_PROJECT_FILTERS,
                PortfolioContract.COLUMN_FILTER_KEY, placeholders, ids);

        for (Project project : projects) {
            project.setTags(tags.get(project.getId()));
            project.setHighlights(highlights.get(project.getId()));
            project.setFilterKeys(filters.get(project.getId()));
        }
    }

    private Map<Long, List<String>> loadChildValues(SQLiteDatabase db, String table,
                                                    String valueColumn, String placeholders,
                                                    List<Long> ids) {
        Map<Long, List<String>> result = new HashMap<>();
        String selection = PortfolioContract.COLUMN_PROJECT_ID + " IN (" + placeholders + ")";
        String[] args = new String[ids.size()];
        for (int i = 0; i < ids.size(); i++) {
            args[i] = String.valueOf(ids.get(i));
        }
        Cursor cursor = db.query(table, null, selection, args, null, null,
                PortfolioContract.COLUMN_PROJECT_ID + " ASC, "
                        + PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                long parentId = cursor.getLong(cursor.getColumnIndexOrThrow(
                        PortfolioContract.COLUMN_PROJECT_ID));
                String value = cursor.getString(cursor.getColumnIndexOrThrow(valueColumn));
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

    private static String placeholders(int count) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append("?");
        }
        return builder.toString();
    }

    private Project readProject(Cursor cursor) {
        int idIndex = cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID);
        return new Project(
                cursor.getLong(idIndex),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_NAME),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_CATEGORY),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_SUMMARY),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_ROLE),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_ENGAGEMENT),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_ORGANIZATION),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_MARKET),
                getInt(cursor, PortfolioContract.COLUMN_PROJECT_PRIVATE) == 1,
                getInt(cursor, PortfolioContract.COLUMN_PROJECT_FEATURED) == 1,
                getInt(cursor, PortfolioContract.COLUMN_PROJECT_COMPACT) == 1,
                getString(cursor, PortfolioContract.COLUMN_PROJECT_OVERVIEW),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_PROBLEM),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_APPROACH),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_DETAIL_NOTE),
                getString(cursor, PortfolioContract.COLUMN_PROJECT_LINK_KEY));
    }

    static String getString(Cursor cursor, String column) {
        int index = cursor.getColumnIndex(column);
        if (index < 0 || cursor.isNull(index)) {
            return "";
        }
        return cursor.getString(index);
    }

    static int getInt(Cursor cursor, String column) {
        int index = cursor.getColumnIndex(column);
        if (index < 0 || cursor.isNull(index)) {
            return 0;
        }
        return cursor.getInt(index);
    }
}
