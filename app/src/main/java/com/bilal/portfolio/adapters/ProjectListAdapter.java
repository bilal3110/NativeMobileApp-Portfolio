package com.bilal.portfolio.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.Project;
import com.bilal.portfolio.ui.widget.TagChipGroup;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows the project list: primary project cards followed by the compact
 * "more projects" section.
 */
public class ProjectListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_PROJECT = 0;
    private static final int TYPE_SECTION_HEADER = 1;
    private static final int TYPE_COMPACT = 2;

    private static final int MAX_VISIBLE_TAGS = 4;

    private final List<Project> projects = new ArrayList<>();
    private final List<Project> compactProjects = new ArrayList<>();
    private final OnProjectClickListener listener;

    public ProjectListAdapter(OnProjectClickListener listener) {
        this.listener = listener;
    }

    /**
     * Replaces both sections of the list.
     */
    public void submitLists(List<Project> newProjects, List<Project> newCompactProjects) {
        projects.clear();
        compactProjects.clear();
        if (newProjects != null) {
            projects.addAll(newProjects);
        }
        if (newCompactProjects != null) {
            compactProjects.addAll(newCompactProjects);
        }
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        if (position < projects.size()) {
            return TYPE_PROJECT;
        }
        if (position == projects.size()) {
            return TYPE_SECTION_HEADER;
        }
        return TYPE_COMPACT;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case TYPE_SECTION_HEADER:
                return new HeaderViewHolder(
                        inflater.inflate(R.layout.item_section_header, parent, false));
            case TYPE_COMPACT:
                return new CompactViewHolder(
                        inflater.inflate(R.layout.item_project_compact, parent, false));
            case TYPE_PROJECT:
            default:
                return new ProjectViewHolder(
                        inflater.inflate(R.layout.item_project_card, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);
        if (viewType == TYPE_PROJECT) {
            ((ProjectViewHolder) holder).bind(projects.get(position));
        } else if (viewType == TYPE_COMPACT) {
            ((CompactViewHolder) holder).bind(compactProjects.get(position - projects.size() - 1));
        } else {
            ((HeaderViewHolder) holder).bind();
        }
    }

    @Override
    public int getItemCount() {
        int total = projects.size();
        if (!compactProjects.isEmpty()) {
            total += 1 + compactProjects.size();
        }
        return total;
    }

    private void openProject(Project project) {
        if (listener != null) {
            listener.onProjectSelected(project.getId());
        }
    }

    class ProjectViewHolder extends RecyclerView.ViewHolder {

        private final TextView name;
        private final TextView summary;
        private final TextView meta;
        private final TagChipGroup tags;
        private final ChipGroup badges;

        ProjectViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.project_name);
            summary = itemView.findViewById(R.id.project_summary);
            meta = itemView.findViewById(R.id.project_meta);
            tags = itemView.findViewById(R.id.project_tags);
            badges = itemView.findViewById(R.id.project_badges);
        }

        void bind(Project project) {
            name.setText(project.getName());
            summary.setText(project.getSummary());
            tags.setTags(limitTags(project.getTags()));

            StringBuilder metaText = new StringBuilder();
            if (project.hasRole()) {
                metaText.append(project.getRole());
            }
            if (project.hasOrganization()) {
                appendSeparator(metaText);
                metaText.append(project.getOrganization());
            }
            if (project.hasMarket()) {
                appendSeparator(metaText);
                metaText.append(project.getMarket());
            }
            if (metaText.length() == 0 && !project.getEngagement().isEmpty()) {
                metaText.append(project.getEngagement());
            }
            meta.setText(metaText.toString());
            meta.setVisibility(metaText.length() == 0 ? View.GONE : View.VISIBLE);

            BadgeBinder.bind(badges, project);
        }

        private void appendSeparator(StringBuilder builder) {
            if (builder.length() > 0) {
                builder.append(" · ");
            }
        }

        private List<String> limitTags(List<String> tags) {
            if (tags.size() <= MAX_VISIBLE_TAGS) {
                return tags;
            }
            return tags.subList(0, MAX_VISIBLE_TAGS);
        }
    }

    class CompactViewHolder extends RecyclerView.ViewHolder {

        private final TextView name;
        private final TextView summary;

        CompactViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.project_name);
            summary = itemView.findViewById(R.id.project_summary);
        }

        void bind(final Project project) {
            name.setText(project.getName());
            summary.setText(project.getSummary());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (listener != null) {
                        listener.onProjectSelected(project.getId());
                    }
                }
            });
        }
    }

    class HeaderViewHolder extends RecyclerView.ViewHolder {

        private final TextView title;

        HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.section_header_title);
        }

        void bind() {
            title.setText(R.string.projects_more_title);
        }
    }
}
