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
import com.bilal.portfolio.activities.Destination;
import com.bilal.portfolio.adapters.FeaturedProjectAdapter;
import com.bilal.portfolio.adapters.OnProjectClickListener;
import com.bilal.portfolio.models.Profile;
import com.bilal.portfolio.models.Project;
import com.bilal.portfolio.models.QuickFact;
import com.bilal.portfolio.models.Testimonial;
import com.bilal.portfolio.repository.PortfolioRepository;
import com.bilal.portfolio.util.ExternalActions;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * The introduction screen: identity, quick facts, featured work and the
 * shortcuts into the rest of the portfolio.
 */
public class HomeFragment extends BaseFragment {

    private ImageView avatar;
    private TextView name;
    private TextView headline;
    private TextView intro;
    private TextView location;
    private TextView feedbackRating;
    private TextView feedbackPerson;
    private TextView feedbackQuote;
    private View feedbackCard;

    private final FeaturedProjectAdapter featuredAdapter = new FeaturedProjectAdapter(
            new OnProjectClickListener() {
                @Override
                public void onProjectSelected(long projectId) {
                    openProject(projectId);
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        avatar = view.findViewById(R.id.home_avatar);
        name = view.findViewById(R.id.home_name);
        headline = view.findViewById(R.id.home_headline);
        intro = view.findViewById(R.id.home_intro);
        location = view.findViewById(R.id.home_location);
        feedbackRating = view.findViewById(R.id.home_feedback_rating);
        feedbackPerson = view.findViewById(R.id.home_feedback_person);
        feedbackQuote = view.findViewById(R.id.home_feedback_quote);
        feedbackCard = view.findViewById(R.id.home_feedback_card);

        RecyclerView featuredList = view.findViewById(R.id.home_featured_list);
        featuredList.setLayoutManager(new LinearLayoutManager(requireContext()));
        featuredList.setAdapter(featuredAdapter);
        featuredList.setItemAnimator(null);

        bindActions(view);
        buildExploreChips(view.findViewById(R.id.home_explore_chips));

        loadContent();
    }

    private void bindActions(View view) {
        view.findViewById(R.id.home_action_projects).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.PROJECTS);
            }
        });
        view.findViewById(R.id.home_action_contact).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.CONTACT);
            }
        });
        view.findViewById(R.id.home_featured_all).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.PROJECTS);
            }
        });
        view.findViewById(R.id.home_action_copy_email).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyEmail(v);
            }
        });
        feedbackCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.TESTIMONIALS);
            }
        });
        view.findViewById(R.id.home_feedback_action).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(Destination.TESTIMONIALS);
            }
        });
    }

    private void buildExploreChips(ChipGroup group) {
        addExploreChip(group, R.string.home_link_projects, Destination.PROJECTS);
        addExploreChip(group, R.string.home_link_skills, Destination.SKILLS);
        addExploreChip(group, R.string.home_link_experience, Destination.EXPERIENCE);
        addExploreChip(group, R.string.home_link_contact, Destination.CONTACT);
    }

    private void addExploreChip(ChipGroup group, int labelRes, final Destination destination) {
        Chip chip = (Chip) LayoutInflater.from(requireContext())
                .inflate(R.layout.item_navigation_chip, group, false);
        chip.setText(labelRes);
        chip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateTo(destination);
            }
        });
        group.addView(chip);
    }

    private void loadContent() {
        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (!hasView()) {
                    return;
                }
                avatar.setImageResource(R.drawable.profile);
                name.setText(profile.getName());
                headline.setText(profile.getHeadline());
                intro.setText(profile.getHeroLine());
                location.setText(profile.getLocation() + " · " + profile.getWorkingPreference());
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });

        repository().loadQuickFacts(new PortfolioRepository.DataCallback<List<QuickFact>>() {
            @Override
            public void onSuccess(List<QuickFact> facts) {
                if (!hasView()) {
                    return;
                }
                bindQuickFact(R.id.home_fact_years, facts, 0);
                bindQuickFact(R.id.home_fact_projects, facts, 1);
                bindQuickFact(R.id.home_fact_clients, facts, 2);
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });

        repository().loadFeaturedProjects(
                new PortfolioRepository.DataCallback<List<Project>>() {
                    @Override
                    public void onSuccess(List<Project> projects) {
                        if (!hasView()) {
                            return;
                        }
                        featuredAdapter.submitList(projects);
                    }

                    @Override
                    public void onError(Exception error) {
                        showMessage(R.string.state_error_body);
                    }
                });

        repository().loadTestimonials(new PortfolioRepository.DataCallback<List<Testimonial>>() {
            @Override
            public void onSuccess(List<Testimonial> testimonials) {
                if (!hasView() || testimonials.isEmpty()) {
                    return;
                }
                Testimonial testimonial = testimonials.get(0);
                feedbackRating.setText(testimonial.getRating());
                feedbackPerson.setText(testimonial.getName() + " · " + testimonial.getRole());
                feedbackQuote.setText("“" + testimonial.getQuote() + "”");
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });
    }

    private void bindQuickFact(int containerId, List<QuickFact> facts, int index) {
        if (index >= facts.size()) {
            return;
        }
        View card = requireView().findViewById(containerId);
        QuickFact fact = facts.get(index);
        ((TextView) card.findViewById(R.id.fact_value)).setText(fact.getValue());
        ((TextView) card.findViewById(R.id.fact_label)).setText(fact.getLabel());
    }

    private void copyEmail(View anchor) {
        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (!hasView()) {
                    return;
                }
                boolean copied = ExternalActions.copyToClipboard(requireContext(),
                        getString(R.string.contact_channel_email), profile.getEmail());
                showMessage(copied ? R.string.action_email_copied : R.string.state_error_body);
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });
    }

    private void showMessage(int messageRes) {
        View view = getView();
        if (view == null) {
            return;
        }
        Snackbar.make(view, messageRes, Snackbar.LENGTH_SHORT).show();
    }
}
