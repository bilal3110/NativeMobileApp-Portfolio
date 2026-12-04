package com.bilal.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.adapters.OnProjectClickListener;
import com.bilal.portfolio.adapters.ProjectListAdapter;
import com.bilal.portfolio.data.PortfolioContract;
import com.bilal.portfolio.models.Project;
import com.bilal.portfolio.repository.PortfolioRepository;
import com.google.android.material.chip.ChipGroup;

import java.util.List;

/**
 * The projects screen with category filters.
 */
public class ProjectsFragment extends BaseFragment {

    private ChipGroup filters;
    private RecyclerView list;
    private View emptyState;

    private final ProjectListAdapter adapter = new ProjectListAdapter(new OnProjectClickListener() {
        @Override
        public void onProjectSelected(long projectId) {
            openProject(projectId);
        }
    });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_projects, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        filters = view.findViewById(R.id.project_filters);
        list = view.findViewById(R.id.project_list);
        emptyState = view.findViewById(R.id.project_empty_state);

        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        list.setAdapter(adapter);
        list.setItemAnimator(null);

        filters.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() {
            @Override
            public void onCheckedChanged(ChipGroup group, List<Integer> checkedIds) {
                loadProjects(currentFilterKey());
            }
        });

        bindEmptyState(view);
        loadProjects(PortfolioContract.FILTER_ALL);
    }

    private void bindEmptyState(View root) {
        ((android.widget.TextView) root.findViewById(R.id.state_title))
                .setText(R.string.projects_empty_title);
        ((android.widget.TextView) root.findViewById(R.id.state_body))
                .setText(R.string.projects_empty_body);
        ((android.widget.ImageView) root.findViewById(R.id.state_icon))
                .setImageResource(R.drawable.ic_filter);
    }

    private String currentFilterKey() {
        int checkedId = filters.getCheckedChipId();
        if (checkedId == R.id.filter_saas) {
            return PortfolioContract.FILTER_SAAS;
        }
        if (checkedId == R.id.filter_client) {
            return PortfolioContract.FILTER_CLIENT_WORK;
        }
        if (checkedId == R.id.filter_business) {
            return PortfolioContract.FILTER_BUSINESS_SYSTEMS;
        }
        if (checkedId == R.id.filter_ai) {
            return PortfolioContract.FILTER_AI_ML;
        }
        return PortfolioContract.FILTER_ALL;
    }

    private void loadProjects(final String filterKey) {
        repository().loadProjects(filterKey, new PortfolioRepository.DataCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> projects) {
                if (!hasView()) {
                    return;
                }
                adapter.submitLists(projects, null);
                loadCompactProjects(filterKey, projects);
            }

            @Override
            public void onError(Exception error) {
                showEmptyState();
            }
        });
    }

    private void loadCompactProjects(final String filterKey, final List<Project> projects) {
        repository().loadCompactProjects(filterKey,
                new PortfolioRepository.DataCallback<List<Project>>() {
                    @Override
                    public void onSuccess(List<Project> compactProjects) {
                        if (!hasView()) {
                            return;
                        }
                        adapter.submitLists(projects, compactProjects);
                        updateEmptyState(projects.isEmpty() && compactProjects.isEmpty());
                    }

                    @Override
                    public void onError(Exception error) {
                        if (hasView()) {
                            adapter.submitLists(projects, null);
                            updateEmptyState(projects.isEmpty());
                        }
                    }
                });
    }

    private void updateEmptyState(boolean isEmpty) {
        list.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        emptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
    }

    private void showEmptyState() {
        if (!hasView()) {
            return;
        }
        updateEmptyState(true);
    }
}
