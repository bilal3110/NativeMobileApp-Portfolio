package com.bilal.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.adapters.SkillGroupAdapter;
import com.bilal.portfolio.models.SkillGroup;
import com.bilal.portfolio.repository.PortfolioRepository;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

/**
 * The skills screen: grouped expertise with category filters.
 */
public class SkillsFragment extends BaseFragment {

    private ChipGroup filters;
    private RecyclerView list;
    private View emptyState;

    private final SkillGroupAdapter adapter = new SkillGroupAdapter();
    private List<SkillGroup> allGroups = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_skills, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        filters = view.findViewById(R.id.skill_filters);
        list = view.findViewById(R.id.skill_list);
        emptyState = view.findViewById(R.id.skill_empty_state);

        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        list.setAdapter(adapter);
        list.setItemAnimator(null);

        ((TextView) view.findViewById(R.id.state_title)).setText(R.string.skills_empty_title);
        ((TextView) view.findViewById(R.id.state_body)).setText(R.string.skills_empty_body);
        ((ImageView) view.findViewById(R.id.state_icon)).setImageResource(R.drawable.ic_layers);

        filters.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() {
            @Override
            public void onCheckedChanged(ChipGroup group, List<Integer> checkedIds) {
                applyFilter(currentGroupTitle());
            }
        });

        loadGroups();
    }

    private void loadGroups() {
        repository().loadSkillGroups(new PortfolioRepository.DataCallback<List<SkillGroup>>() {
            @Override
            public void onSuccess(List<SkillGroup> groups) {
                if (!hasView()) {
                    return;
                }
                allGroups = groups;
                applyFilter(currentGroupTitle());
            }

            @Override
            public void onError(Exception error) {
                if (hasView()) {
                    list.setVisibility(View.GONE);
                    emptyState.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private String currentGroupTitle() {
        int checkedId = filters.getCheckedChipId();
        if (checkedId == R.id.skill_filter_backend) {
            return getString(R.string.skills_group_backend);
        }
        if (checkedId == R.id.skill_filter_ai) {
            return getString(R.string.skills_group_ai);
        }
        if (checkedId == R.id.skill_filter_frontend) {
            return getString(R.string.skills_group_frontend);
        }
        if (checkedId == R.id.skill_filter_data) {
            return getString(R.string.skills_group_data);
        }
        if (checkedId == R.id.skill_filter_tools) {
            return getString(R.string.skills_group_tools);
        }
        return null;
    }

    private void applyFilter(String groupTitle) {
        if (allGroups == null) {
            return;
        }
        List<SkillGroup> filtered = new ArrayList<>();
        for (SkillGroup group : allGroups) {
            if (groupTitle == null || group.getTitle().equals(groupTitle)) {
                filtered.add(group);
            }
        }
        adapter.submitList(filtered);
        list.setVisibility(filtered.isEmpty() ? View.GONE : View.VISIBLE);
        emptyState.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
