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
import androidx.viewpager2.widget.ViewPager2;

import com.bilal.portfolio.R;
import com.bilal.portfolio.adapters.TestimonialPagerAdapter;
import com.bilal.portfolio.models.Testimonial;
import com.bilal.portfolio.repository.PortfolioRepository;

import java.util.List;

/**
 * The client feedback screen: one swipeable testimonial at a time.
 */
public class TestimonialsFragment extends BaseFragment {

    private ViewPager2 pager;
    private View emptyState;
    private LinearLayout indicator;
    private TextView position;

    private final TestimonialPagerAdapter adapter = new TestimonialPagerAdapter();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_testimonials, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        pager = view.findViewById(R.id.testimonial_pager);
        emptyState = view.findViewById(R.id.testimonial_empty_state);
        indicator = view.findViewById(R.id.testimonial_indicator);
        position = view.findViewById(R.id.testimonial_position);

        ((TextView) view.findViewById(R.id.state_title)).setText(R.string.state_empty_title);
        ((TextView) view.findViewById(R.id.state_body)).setText(R.string.state_empty_body);
        ((ImageView) view.findViewById(R.id.state_icon)).setImageResource(R.drawable.ic_star);

        pager.setAdapter(adapter);
        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updatePosition(position);
            }
        });

        repository().loadTestimonials(new PortfolioRepository.DataCallback<List<Testimonial>>() {
            @Override
            public void onSuccess(List<Testimonial> testimonials) {
                if (!hasView()) {
                    return;
                }
                adapter.submitList(testimonials);
                boolean isEmpty = testimonials.isEmpty();
                pager.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
                emptyState.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
                indicator.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
                position.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
                buildIndicator(testimonials.size());
                if (!isEmpty) {
                    updatePosition(0);
                }
            }

            @Override
            public void onError(Exception error) {
                if (!hasView()) {
                    return;
                }
                pager.setVisibility(View.GONE);
                emptyState.setVisibility(View.VISIBLE);
                indicator.setVisibility(View.GONE);
                position.setVisibility(View.GONE);
            }
        });
    }

    private void buildIndicator(int count) {
        indicator.removeAllViews();
        if (count <= 1) {
            return;
        }
        int size = Math.round(8 * getResources().getDisplayMetrics().density);
        int margin = Math.round(4 * getResources().getDisplayMetrics().density);
        for (int index = 0; index < count; index++) {
            View dot = new View(requireContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(size, size);
            params.setMarginStart(margin);
            params.setMarginEnd(margin);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.bg_indicator_dot);
            indicator.addView(dot);
        }
    }

    private void updatePosition(int current) {
        int count = adapter.getItemCount();
        if (count == 0) {
            return;
        }
        position.setText(getString(R.string.testimonials_position, current + 1, count));
        for (int index = 0; index < indicator.getChildCount(); index++) {
            View dot = indicator.getChildAt(index);
            dot.setSelected(index == current);
        }
    }
}
