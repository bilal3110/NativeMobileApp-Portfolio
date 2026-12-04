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

import java.util.ArrayList;
import java.util.List;

/**
 * Shows the featured projects on the home screen.
 */
public class FeaturedProjectAdapter extends RecyclerView.Adapter<FeaturedProjectAdapter.ViewHolder> {

    private final List<Project> projects = new ArrayList<>();
    private final OnProjectClickListener listener;

    public FeaturedProjectAdapter(OnProjectClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<Project> newProjects) {
        projects.clear();
        if (newProjects != null) {
            projects.addAll(newProjects);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_featured_project, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(projects.get(position));
    }

    @Override
    public int getItemCount() {
        return projects.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView name;
        private final TextView category;
        private final TextView summary;
        private final TagChipGroup tags;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.project_name);
            category = itemView.findViewById(R.id.project_category);
            summary = itemView.findViewById(R.id.project_summary);
            tags = itemView.findViewById(R.id.project_tags);
        }

        void bind(final Project project) {
            name.setText(project.getName());
            category.setText(project.getCategory());
            category.setVisibility(project.getCategory().isEmpty() ? View.GONE : View.VISIBLE);
            summary.setText(project.getSummary());
            tags.setTags(project.getTags());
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
}
