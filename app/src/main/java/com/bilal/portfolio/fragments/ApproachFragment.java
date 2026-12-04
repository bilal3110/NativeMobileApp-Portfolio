package com.bilal.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.ApproachPrinciple;
import com.bilal.portfolio.repository.PortfolioRepository;

import java.util.List;

/**
 * The approach screen: the working principles behind the work.
 */
public class ApproachFragment extends BaseFragment {

    private LinearLayout container;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_approach, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        container = view.findViewById(R.id.approach_container);

        repository().loadApproachPrinciples(
                new PortfolioRepository.DataCallback<List<ApproachPrinciple>>() {
                    @Override
                    public void onSuccess(List<ApproachPrinciple> principles) {
                        if (!hasView()) {
                            return;
                        }
                        container.removeAllViews();
                        LayoutInflater inflater = LayoutInflater.from(requireContext());
                        for (ApproachPrinciple principle : principles) {
                            View card = inflater.inflate(R.layout.item_approach, container, false);
                            ((TextView) card.findViewById(R.id.approach_number))
                                    .setText(String.valueOf(principle.getNumber()));
                            ((TextView) card.findViewById(R.id.approach_title))
                                    .setText(principle.getTitle());
                            ((TextView) card.findViewById(R.id.approach_description))
                                    .setText(principle.getDescription());
                            container.addView(card);
                        }
                    }

                    @Override
                    public void onError(Exception error) {
                        // The screen simply stays empty when content is unavailable.
                    }
                });
    }
}
