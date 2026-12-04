package com.bilal.portfolio.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.bilal.portfolio.models.SkillGroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data access for skill groups and the skills they contain.
 */
public class SkillDao {

    private final PortfolioDatabase database;

    public SkillDao(PortfolioDatabase database) {
        this.database = database;
    }

    /**
     * Loads every skill group. Filtering by category happens in the UI layer
     * because a group is the smallest meaningful unit of the skills screen.
     */
    public List<SkillGroup> findSkillGroups() {
        SQLiteDatabase db = database.getReadableDatabase();
        List<SkillGroup> groups = new ArrayList<>();

        Cursor cursor = db.query(PortfolioContract.TABLE_SKILL_GROUPS, null, null, null,
                null, null, PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (cursor.moveToNext()) {
                groups.add(new SkillGroup(
                        cursor.getLong(cursor.getColumnIndexOrThrow(PortfolioContract.COLUMN_ID)),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_GROUP_TITLE),
                        ProjectDao.getString(cursor, PortfolioContract.COLUMN_GROUP_DESCRIPTION)));
            }
        } finally {
            cursor.close();
        }

        if (groups.isEmpty()) {
            return groups;
        }

        Map<Long, List<String>> skillsByGroup = new HashMap<>();
        Cursor skillCursor = db.query(PortfolioContract.TABLE_SKILLS, null, null, null,
                null, null, PortfolioContract.COLUMN_GROUP_ID + " ASC, "
                        + PortfolioContract.COLUMN_POSITION + " ASC");
        try {
            while (skillCursor.moveToNext()) {
                long groupId = skillCursor.getLong(skillCursor.getColumnIndexOrThrow(
                        PortfolioContract.COLUMN_GROUP_ID));
                String name = ProjectDao.getString(skillCursor, PortfolioContract.COLUMN_SKILL_NAME);
                List<String> skills = skillsByGroup.get(groupId);
                if (skills == null) {
                    skills = new ArrayList<>();
                    skillsByGroup.put(groupId, skills);
                }
                skills.add(name);
            }
        } finally {
            skillCursor.close();
        }

        for (SkillGroup group : groups) {
            group.setSkills(skillsByGroup.get(group.getId()));
        }
        return groups;
    }
}
