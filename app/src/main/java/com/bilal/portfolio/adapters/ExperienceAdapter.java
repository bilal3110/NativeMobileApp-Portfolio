package com.bilal.portfolio.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.Experience;
import com.bilal.portfolio.ui.view.ExpandableSectionView;
import com.bilal.portfolio.ui.widget.TagChipGroup;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Shows the professional timeline. Tapping a role reveals the selected
 * contributions and the technologies used.
 */
public class ExperienceAdapter extends RecyclerView.Adapter<ExperienceAdapter.ViewHolder> {

    private final List<Experience> experiences = new ArrayList<>();
    private final Set<Long> expandedRoles = new HashSet<>();

    public void submitList(List<Experience> newExperiences) {
        experiences.clear();
        if (newExperiences != null) {
            experiences.addAll(newExperiences);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_experience, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(experiences.get(position));
    }

    @Override
    public int getItemCount() {
        return experiences.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView role;
        private final TextView organization;
        private final TextView period;
        private final TextView summary;
        private final TextView focus;
        private final ExpandableSectionView contributionsSection;
        private final ExpandableSectionView technologiesSection;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            role = itemView.findViewById(R.id.experience_role);
            organization = itemView.findViewById(R.id.experience_organization);
            period = itemView.findViewById(R.id.experience_period);
            summary = itemView.findViewById(R.id.experience_summary);
            focus = itemView.findViewById(R.id.experience_focus);
            contributionsSection = itemView.findViewById(R.id.experience_contributions_section);
            technologiesSection = itemView.findViewById(R.id.experience_technologies_section);
        }

        void bind(final Experience experience) {
            role.setText(experience.getRole());
            organization.setText(experience.getOrganization());
            organization.setVisibility(experience.hasOrganization() ? View.VISIBLE : View.GONE);
            period.setText(experience.getPeriod());
            summary.setText(experience.getSummary());
            summary.setVisibility(experience.getSummary().isEmpty() ? View.GONE : View.VISIBLE);

            if (experience.getFocus().isEmpty()) {
                focus.setVisibility(View.GONE);
            } else {
                focus.setVisibility(View.VISIBLE);
                focus.setText(itemView.getContext().getString(R.string.experience_focus_label)
                        + " · " + experience.getFocus());
            }

            contributionsSection.setTitle(
                    itemView.getContext().getString(R.string.experience_contributions_label));
            contributionsSection.setContent(buildListContent(experience.getContributions()));

            technologiesSection.setTitle(
                    itemView.getContext().getString(R.string.experience_technologies_label));
            TagChipGroup technologyTags = new TagChipGroup(itemView.getContext());
            technologyTags.setTags(experience.getTechnologies());
            technologiesSection.setContent(technologyTags);

            contributionsSection.setExpanded(expandedRoles.contains(experience.getId()), false);
            technologiesSection.setExpanded(false, false);
        }

        private View buildListContent(List<String> entries) {
            LinearLayout container = new LinearLayout(itemView.getContext());
            container.setOrientation(LinearLayout.VERTICAL);
            LayoutInflater inflater = LayoutInflater.from(itemView.getContext());
            for (String entry : entries) {
                View row = inflater.inflate(R.layout.item_value_row, container, false);
                TextView text = row.findViewById(R.id.value_text);
                text.setText(entry);
                container.addView(row);
            }
            return container;
        }
    }
}
