package com.bilal.portfolio.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;

import androidx.core.content.ContextCompat;

import com.bilal.portfolio.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

/**
 * Chip group that renders a list of read-only technology tags.
 *
 * <p>The tags are decorative labels, so they are not focusable and are not
 * announced as buttons by screen readers.</p>
 */
public class TagChipGroup extends ChipGroup {

    public TagChipGroup(Context context) {
        this(context, null);
    }

    public TagChipGroup(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TagChipGroup(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setChipSpacing((int) dpToPx(6));
    }

    /**
     * Replaces the tags shown by this group.
     */
    public void setTags(java.util.List<String> tags) {
        removeAllViews();
        if (tags == null) {
            return;
        }
        for (String tag : tags) {
            if (tag == null || tag.trim().isEmpty()) {
                continue;
            }
            addView(createTagChip(tag.trim()));
        }
        setVisibility(getChildCount() == 0 ? GONE : VISIBLE);
    }

    private Chip createTagChip(String label) {
        Chip chip = new Chip(getContext());
        chip.setText(label);
        chip.setClickable(false);
        chip.setFocusable(false);
        chip.setEnsureMinTouchTargetSize(false);
        chip.setChipBackgroundColor(ColorStateList.valueOf(
                ContextCompat.getColor(getContext(), R.color.color_surface_elevated)));
        chip.setChipStrokeColor(ColorStateList.valueOf(
                ContextCompat.getColor(getContext(), R.color.color_outline_subtle)));
        chip.setChipStrokeWidth(dpToPx(1));
        chip.setTextColor(ContextCompat.getColor(getContext(), R.color.color_text_secondary));
        chip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        chip.setChipStartPadding(dpToPx(10));
        chip.setChipEndPadding(dpToPx(10));
        chip.setTextStartPadding(0f);
        chip.setTextEndPadding(0f);
        chip.setMinHeight((int) dpToPx(28));
        chip.setVisibility(View.VISIBLE);
        return chip;
    }

    private float dpToPx(int dp) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp,
                getResources().getDisplayMetrics());
    }
}
