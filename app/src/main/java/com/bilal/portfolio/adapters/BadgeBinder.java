package com.bilal.portfolio.adapters;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.Project;
import com.google.android.material.chip.ChipGroup;

/**
 * Builds the small status badges shown on a project card.
 *
 * <p>Badges keep the ownership and engagement type visible on the card so the
 * difference between private, client and personal work is never lost.</p>
 */
public final class BadgeBinder {

    private BadgeBinder() {
    }

    public static void bind(ChipGroup group, Project project) {
        group.removeAllViews();
        Context context = group.getContext();

        if (!project.getCategory().isEmpty()) {
            addBadge(context, group, project.getCategory(), false);
        }
        if (project.isPrivate()) {
            addBadge(context, group, context.getString(R.string.projects_badge_private), true);
        }
        int engagementBadge = engagementBadgeFor(context, project.getEngagement());
        if (engagementBadge != 0) {
            addBadge(context, group, context.getString(engagementBadge), true);
        }
        if (project.isFeatured()) {
            addBadge(context, group, context.getString(R.string.projects_badge_featured), true);
        }

        group.setVisibility(group.getChildCount() == 0 ? View.GONE : View.VISIBLE);
    }

    private static int engagementBadgeFor(Context context, String engagement) {
        if (engagement.isEmpty()) {
            return 0;
        }
        String value = engagement.toLowerCase();
        if (value.contains("internship")) {
            return R.string.projects_badge_internship;
        }
        if (value.contains("client")) {
            return R.string.projects_badge_client;
        }
        if (value.contains("personal")) {
            return R.string.projects_badge_personal;
        }
        return 0;
    }

    private static void addBadge(Context context, ChipGroup group, String text, boolean accent) {
        TextView badge = new TextView(context);
        badge.setText(text);
        badge.setTextAppearance(R.style.TextAppearance_Portfolio_Tag);
        badge.setTextColor(context.getColor(accent
                ? R.color.color_primary_variant : R.color.color_text_secondary));
        badge.setBackgroundResource(accent
                ? R.drawable.bg_badge_accent : R.drawable.bg_badge);
        badge.setPadding(dp(context, 8), dp(context, 4), dp(context, 8), dp(context, 4));
        badge.setLayoutParams(new ChipGroup.LayoutParams(
                ChipGroup.LayoutParams.WRAP_CONTENT, ChipGroup.LayoutParams.WRAP_CONTENT));
        group.addView(badge);
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
