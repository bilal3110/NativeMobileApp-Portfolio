package com.bilal.portfolio.adapters;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.SkillGroup;
import com.bilal.portfolio.ui.widget.TagChipGroup;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Shows skill groups as expandable cards.
 */
public class SkillGroupAdapter extends RecyclerView.Adapter<SkillGroupAdapter.ViewHolder> {

    private final List<SkillGroup> groups = new ArrayList<>();
    private final Set<Long> expandedGroups = new HashSet<>();

    public void submitList(List<SkillGroup> newGroups) {
        groups.clear();
        if (newGroups != null) {
            groups.addAll(newGroups);
        }
        Set<Long> stillPresent = new HashSet<>();
        for (SkillGroup group : groups) {
            if (expandedGroups.contains(group.getId())) {
                stillPresent.add(group.getId());
            }
        }
        expandedGroups.clear();
        expandedGroups.addAll(stillPresent);
        if (expandedGroups.isEmpty() && !groups.isEmpty()) {
            expandedGroups.add(groups.get(0).getId());
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_skill_group, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(groups.get(position));
    }

    @Override
    public int getItemCount() {
        return groups.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        private final View header;
        private final TextView title;
        private final TextView description;
        private final ImageView chevron;
        private final TagChipGroup items;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            header = itemView.findViewById(R.id.skill_header);
            title = itemView.findViewById(R.id.skill_group_title);
            description = itemView.findViewById(R.id.skill_group_description);
            chevron = itemView.findViewById(R.id.skill_chevron);
            items = itemView.findViewById(R.id.skill_group_items);
        }

        void bind(final SkillGroup group) {
            title.setText(group.getTitle());
            description.setText(group.getDescription());
            items.setTags(group.getSkills());

            final boolean isExpanded = expandedGroups.contains(group.getId());
            applyExpansion(isExpanded, false);

            header.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    boolean expanded = expandedGroups.contains(group.getId());
                    if (expanded) {
                        expandedGroups.remove(group.getId());
                    } else {
                        expandedGroups.add(group.getId());
                    }
                    applyExpansion(!expanded, true);
                }
            });
        }

        private void applyExpansion(boolean expanded, boolean animate) {
            if (expanded) {
                items.setVisibility(View.VISIBLE);
            } else {
                items.setVisibility(View.GONE);
            }
            if (animate) {
                ObjectAnimator.ofFloat(chevron, "rotation", chevron.getRotation(),
                        expanded ? 180f : 0f).setDuration(160).start();
            } else {
                chevron.setRotation(expanded ? 180f : 0f);
            }
            header.setSelected(expanded);
        }
    }
}
