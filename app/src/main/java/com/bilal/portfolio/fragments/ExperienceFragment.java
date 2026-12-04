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
import com.bilal.portfolio.adapters.ExperienceAdapter;
import com.bilal.portfolio.models.Experience;
import com.bilal.portfolio.repository.PortfolioRepository;

import java.util.List;

/**
 * The experience screen: a vertical timeline of roles.
 */
public class ExperienceFragment extends BaseFragment {

    private RecyclerView list;
    private View emptyState;

    private final ExperienceAdapter adapter = new ExperienceAdapter();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_experience, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        list = view.findViewById(R.id.experience_list);
        emptyState = view.findViewById(R.id.experience_empty_state);

        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        list.setAdapter(adapter);
        list.setItemAnimator(null);

        ((TextView) view.findViewById(R.id.state_title)).setText(R.string.state_empty_title);
        ((TextView) view.findViewById(R.id.state_body)).setText(R.string.state_empty_body);
        ((ImageView) view.findViewById(R.id.state_icon)).setImageResource(R.drawable.ic_work);

        repository().loadExperiences(new PortfolioRepository.DataCallback<List<Experience>>() {
            @Override
            public void onSuccess(List<Experience> experiences) {
                if (!hasView()) {
                    return;
                }
                adapter.submitList(experiences);
                list.setVisibility(experiences.isEmpty() ? View.GONE : View.VISIBLE);
                emptyState.setVisibility(experiences.isEmpty() ? View.VISIBLE : View.GONE);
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
}
