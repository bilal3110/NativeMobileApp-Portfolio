package com.bilal.portfolio.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.adapters.BadgeBinder;
import com.bilal.portfolio.config.ExternalLinks;
import com.bilal.portfolio.models.Project;
import com.bilal.portfolio.repository.PortfolioRepository;
import com.bilal.portfolio.ui.view.ExpandableSectionView;
import com.bilal.portfolio.ui.widget.TagChipGroup;
import com.bilal.portfolio.util.ExternalActions;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;

/**
 * The detail screen of a single project.
 */
public class ProjectDetailActivity extends AppCompatActivity {

    private static final String EXTRA_PROJECT_ID = "extra_project_id";

    private View scroll;
    private ProgressBar progress;
    private View state;
    private TextView name;
    private TextView category;
    private ChipGroup badges;
    private LinearLayout metaContainer;
    private TextView overview;
    private ExpandableSectionView problemSection;
    private ExpandableSectionView approachSection;
    private View problemDivider;
    private TextView highlightsHeader;
    private LinearLayout highlightsContainer;
    private TextView stackHeader;
    private TagChipGroup stack;
    private View noteCard;
    private TextView note;
    private View externalAction;

    private long projectId;

    public static void start(Context context, long projectId) {
        Intent intent = new Intent(context, ProjectDetailActivity.class);
        intent.putExtra(EXTRA_PROJECT_ID, projectId);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_project_detail);

        projectId = getIntent().getLongExtra(EXTRA_PROJECT_ID, -1);

        bindViews();
        applyWindowInsets();
        loadProject();
    }

    private void bindViews() {
        scroll = findViewById(R.id.detail_scroll);
        progress = findViewById(R.id.detail_progress);
        state = findViewById(R.id.detail_state);
        name = findViewById(R.id.detail_name);
        category = findViewById(R.id.detail_category);
        badges = findViewById(R.id.detail_badges);
        metaContainer = findViewById(R.id.detail_meta_container);
        overview = findViewById(R.id.detail_overview);
        problemSection = findViewById(R.id.detail_problem_section);
        approachSection = findViewById(R.id.detail_approach_section);
        problemDivider = findViewById(R.id.detail_problem_divider);
        highlightsHeader = findViewById(R.id.detail_highlights_header);
        highlightsContainer = findViewById(R.id.detail_highlights_container);
        stackHeader = findViewById(R.id.detail_stack_header);
        stack = findViewById(R.id.detail_stack);
        noteCard = findViewById(R.id.detail_note_card);
        note = findViewById(R.id.detail_note);
        externalAction = findViewById(R.id.detail_external_action);

        ((TextView) state.findViewById(R.id.state_title)).setText(R.string.state_error_title);
        ((TextView) state.findViewById(R.id.state_body)).setText(R.string.detail_error_missing);
        ((ImageView) state.findViewById(R.id.state_icon)).setImageResource(R.drawable.ic_code);

        ((Toolbar) findViewById(R.id.detail_toolbar))
                .setNavigationOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        finish();
                    }
                });

        externalAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openExternalLink();
            }
        });
    }

    private void applyWindowInsets() {
        final View toolbar = findViewById(R.id.detail_toolbar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail_root),
                new OnApplyWindowInsetsListener() {
                    @Override
                    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
                        Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                                | WindowInsetsCompat.Type.displayCutout());
                        toolbar.setPadding(toolbar.getPaddingLeft(), bars.top,
                                toolbar.getPaddingRight(), toolbar.getPaddingBottom());
                        scroll.setPadding(scroll.getPaddingLeft(), scroll.getPaddingTop(),
                                scroll.getPaddingRight(), bars.bottom);
                        return insets;
                    }
                });
    }

    private void loadProject() {
        if (projectId < 0) {
            showError();
            return;
        }
        PortfolioRepository.getInstance(this).loadProject(projectId,
                new PortfolioRepository.DataCallback<Project>() {
                    @Override
                    public void onSuccess(Project project) {
                        if (project == null) {
                            showError();
                            return;
                        }
                        bindProject(project);
                    }

                    @Override
                    public void onError(Exception error) {
                        showError();
                    }
                });
    }

    private void bindProject(Project project) {
        progress.setVisibility(View.GONE);
        scroll.setVisibility(View.VISIBLE);
        state.setVisibility(View.GONE);

        name.setText(project.getName());
        category.setText(project.getCategory());
        category.setVisibility(project.getCategory().isEmpty() ? View.GONE : View.VISIBLE);
        BadgeBinder.bind(badges, project);

        bindMeta(project);
        overview.setText(project.getOverview());

        bindSection(problemSection, R.string.detail_section_problem, project.getProblem());
        bindSection(approachSection, R.string.detail_section_approach, project.getApproach());
        problemDivider.setVisibility(
                project.getProblem().isEmpty() && project.getApproach().isEmpty()
                        ? View.GONE : View.VISIBLE);

        bindHighlights(project);
        bindStack(project);
        bindNote(project);
        bindExternalAction(project);
    }

    private void bindMeta(Project project) {
        metaContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);
        addMetaRow(inflater, R.string.detail_label_role, project.getRole());
        addMetaRow(inflater, R.string.detail_label_engagement, project.getEngagement());
        addMetaRow(inflater, R.string.detail_label_organization, project.getOrganization());
        addMetaRow(inflater, R.string.detail_label_market, project.getMarket());
        metaContainer.setVisibility(metaContainer.getChildCount() == 0 ? View.GONE : View.VISIBLE);
    }

    private void addMetaRow(LayoutInflater inflater, int labelRes, String value) {
        if (value == null || value.trim().isEmpty()) {
            return;
        }
        View row = inflater.inflate(R.layout.item_detail_meta, metaContainer, false);
        ((TextView) row.findViewById(R.id.meta_label)).setText(labelRes);
        ((TextView) row.findViewById(R.id.meta_value)).setText(value);
        metaContainer.addView(row);
    }

    private void bindSection(ExpandableSectionView section, int titleRes, String body) {
        if (body == null || body.trim().isEmpty()) {
            section.setVisibility(View.GONE);
            return;
        }
        section.setVisibility(View.VISIBLE);
        section.setTitle(getString(titleRes));
        TextView content = new TextView(this);
        content.setText(body);
        content.setTextAppearance(R.style.TextAppearance_Portfolio_Body);
        int padding = getResources().getDimensionPixelSize(R.dimen.spacing_xs);
        content.setPadding(0, 0, 0, padding);
        section.setContent(content);
        section.setExpanded(false, false);
    }

    private void bindHighlights(Project project) {
        highlightsContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);
        for (String highlight : project.getHighlights()) {
            View row = inflater.inflate(R.layout.item_value_row, highlightsContainer, false);
            ((TextView) row.findViewById(R.id.value_text)).setText(highlight);
            highlightsContainer.addView(row);
        }
        boolean hasHighlights = highlightsContainer.getChildCount() > 0;
        highlightsHeader.setVisibility(hasHighlights ? View.VISIBLE : View.GONE);
        highlightsContainer.setVisibility(hasHighlights ? View.VISIBLE : View.GONE);
    }

    private void bindStack(Project project) {
        stack.setTags(project.getTags());
        boolean hasStack = !project.getTags().isEmpty();
        stackHeader.setVisibility(hasStack ? View.VISIBLE : View.GONE);
        stack.setVisibility(hasStack ? View.VISIBLE : View.GONE);
    }

    private void bindNote(Project project) {
        if (project.hasDetailNote()) {
            note.setText(project.getDetailNote());
            noteCard.setVisibility(View.VISIBLE);
        } else {
            noteCard.setVisibility(View.GONE);
        }
    }

    private void bindExternalAction(Project project) {
        String url = ExternalLinks.resolve(this, project.getLinkKey());
        if (url.isEmpty()) {
            externalAction.setVisibility(View.GONE);
            return;
        }
        externalAction.setVisibility(View.VISIBLE);
        externalAction.setTag(url);
    }

    private void openExternalLink() {
        Object tag = externalAction.getTag();
        if (!(tag instanceof String)) {
            showError();
            return;
        }
        if (!ExternalActions.openUrl(this, (String) tag)) {
            Snackbar.make(findViewById(R.id.detail_scroll), R.string.contact_error_no_app,
                    Snackbar.LENGTH_SHORT).show();
        }
    }

    private void showError() {
        progress.setVisibility(View.GONE);
        scroll.setVisibility(View.GONE);
        state.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putLong(EXTRA_PROJECT_ID, projectId);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        projectId = savedInstanceState.getLong(EXTRA_PROJECT_ID, projectId);
    }
}
