package com.bilal.portfolio.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bilal.portfolio.R;
import com.bilal.portfolio.activities.Destination;
import com.bilal.portfolio.models.EducationEntry;
import com.bilal.portfolio.models.Experience;
import com.bilal.portfolio.models.Profile;
import com.bilal.portfolio.repository.PortfolioRepository;

import java.util.List;

/**
 * The about screen: biography, values, education and an experience snapshot.
 */
public class AboutFragment extends BaseFragment {

    private TextView bio;
    private LinearLayout valuesContainer;
    private LinearLayout educationContainer;
    private LinearLayout experienceContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_about, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bio = view.findViewById(R.id.about_bio);
        valuesContainer = view.findViewById(R.id.about_values_container);
        educationContainer = view.findViewById(R.id.about_education_container);
        experienceContainer = view.findViewById(R.id.about_experience_container);

        view.findViewById(R.id.about_experience_all).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.EXPERIENCE);
            }
        });
        view.findViewById(R.id.about_services_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.SERVICES);
            }
        });
        view.findViewById(R.id.about_approach_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.APPROACH);
            }
        });

        loadContent();
    }

    private void loadContent() {
        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (hasView()) {
                    bio.setText(profile.getIntro());
                }
            }

            @Override
            public void onError(Exception error) {
                // The biography is the only profile field used here.
            }
        });

        repository().loadValues(new PortfolioRepository.DataCallback<List<String>>() {
            @Override
            public void onSuccess(List<String> values) {
                if (!hasView()) {
                    return;
                }
                valuesContainer.removeAllViews();
                LayoutInflater inflater = LayoutInflater.from(requireContext());
                for (String value : values) {
                    View row = inflater.inflate(R.layout.item_value_row, valuesContainer, false);
                    ((TextView) row.findViewById(R.id.value_text)).setText(value);
                    valuesContainer.addView(row);
                }
            }

            @Override
            public void onError(Exception error) {
                // Values are optional content for this screen.
            }
        });

        repository().loadEducation(
                new PortfolioRepository.DataCallback<List<EducationEntry>>() {
                    @Override
                    public void onSuccess(List<EducationEntry> entries) {
                        if (!hasView()) {
                            return;
                        }
                        educationContainer.removeAllViews();
                        LayoutInflater inflater = LayoutInflater.from(requireContext());
                        for (EducationEntry entry : entries) {
                            View row = inflater.inflate(R.layout.item_education_row,
                                    educationContainer, false);
                            ((TextView) row.findViewById(R.id.education_degree)).setText(entry.getDegree());
                            ((TextView) row.findViewById(R.id.education_institution))
                                    .setText(entry.getInstitution());
                            educationContainer.addView(row);
                        }
                    }

                    @Override
                    public void onError(Exception error) {
                        // Education is optional content for this screen.
                    }
                });

        repository().loadExperiences(new PortfolioRepository.DataCallback<List<Experience>>() {
            @Override
            public void onSuccess(List<Experience> experiences) {
                if (!hasView()) {
                    return;
                }
                experienceContainer.removeAllViews();
                LayoutInflater inflater = LayoutInflater.from(requireContext());
                for (final Experience experience : experiences) {
                    View card = inflater.inflate(R.layout.item_experience_snapshot,
                            experienceContainer, false);
                    ((TextView) card.findViewById(R.id.experience_role)).setText(experience.getRole());
                    ((TextView) card.findViewById(R.id.experience_organization))
                            .setText(experience.getOrganization());
                    ((TextView) card.findViewById(R.id.experience_period))
                            .setText(experience.getPeriod());
                    ((TextView) card.findViewById(R.id.experience_summary))
                            .setText(experience.getSummary());
                    card.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            navigateTo(Destination.EXPERIENCE);
                        }
                    });
                    experienceContainer.addView(card);
                }
            }

            @Override
            public void onError(Exception error) {
                // The snapshot is optional content for this screen.
            }
        });
    }
}
