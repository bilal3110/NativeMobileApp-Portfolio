package com.bilal.portfolio.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.view.ViewCompat;

import com.bilal.portfolio.R;

/**
 * Reusable section that can be expanded and collapsed.
 *
 * <p>Used by the project detail screen, the experience timeline and the
 * skills screen so that every disclosure behaves the same way.</p>
 */
public class ExpandableSectionView extends LinearLayout {

    private static final long ANIMATION_DURATION = 160L;

    private TextView titleView;
    private ImageView chevronView;
    private ViewGroup contentView;
    private boolean expanded;

    public ExpandableSectionView(Context context) {
        this(context, null);
    }

    public ExpandableSectionView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ExpandableSectionView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(VERTICAL);
        LayoutInflater.from(context).inflate(R.layout.view_expandable_section, this, true);
        titleView = findViewById(R.id.section_title);
        chevronView = findViewById(R.id.section_chevron);
        contentView = findViewById(R.id.section_content);
        findViewById(R.id.section_header).setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                setExpanded(!expanded, true);
            }
        });
    }

    public void setTitle(CharSequence title) {
        titleView.setText(title);
        updateAccessibilityState();
    }

    /**
     * Replaces the content of the section.
     *
     * @param content a single view, already laid out for the section
     */
    public void setContent(View content) {
        contentView.removeAllViews();
        if (content != null) {
            contentView.addView(content, new LayoutParams(
                    LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        }
    }

    public boolean isExpanded() {
        return expanded;
    }

    /**
     * Expands or collapses the section.
     *
     * @param animate true to fade the content in or out
     */
    public void setExpanded(boolean expanded, boolean animate) {
        this.expanded = expanded;
        chevronView.setRotation(expanded ? 180f : 0f);
        if (expanded) {
            contentView.setVisibility(VISIBLE);
            if (animate) {
                contentView.setAlpha(0f);
                contentView.animate().alpha(1f).setDuration(ANIMATION_DURATION).start();
            }
        } else {
            if (animate) {
                contentView.animate().alpha(0f).setDuration(ANIMATION_DURATION)
                        .withEndAction(new Runnable() {
                            @Override
                            public void run() {
                                contentView.setVisibility(GONE);
                                contentView.setAlpha(1f);
                            }
                        }).start();
            } else {
                contentView.setVisibility(GONE);
            }
        }
        updateAccessibilityState();
    }

    private void updateAccessibilityState() {
        CharSequence title = titleView.getText();
        View header = findViewById(R.id.section_header);
        header.setContentDescription(title);
        ViewCompat.setStateDescription(header, expanded
                ? getContext().getString(R.string.action_collapse)
                : getContext().getString(R.string.action_expand));
    }
}
