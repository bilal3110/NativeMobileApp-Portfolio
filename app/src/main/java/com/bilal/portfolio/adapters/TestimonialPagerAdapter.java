package com.bilal.portfolio.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.Testimonial;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter backing the swipeable client feedback carousel.
 */
public class TestimonialPagerAdapter extends RecyclerView.Adapter<TestimonialPagerAdapter.ViewHolder> {

    private final List<Testimonial> testimonials = new ArrayList<>();

    public void submitList(List<Testimonial> newTestimonials) {
        testimonials.clear();
        if (newTestimonials != null) {
            testimonials.addAll(newTestimonials);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_testimonial, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(testimonials.get(position));
    }

    @Override
    public int getItemCount() {
        return testimonials.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView rating;
        private final TextView quote;
        private final TextView name;
        private final TextView role;
        private final TextView project;
        private final TextView relatedWork;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            rating = itemView.findViewById(R.id.testimonial_rating);
            quote = itemView.findViewById(R.id.testimonial_quote);
            name = itemView.findViewById(R.id.testimonial_name);
            role = itemView.findViewById(R.id.testimonial_role);
            project = itemView.findViewById(R.id.testimonial_project);
            relatedWork = itemView.findViewById(R.id.testimonial_related);
        }

        void bind(Testimonial testimonial) {
            rating.setText(testimonial.getRating());
            rating.setContentDescription(itemView.getContext()
                    .getString(R.string.a11y_rating, testimonial.getRating()));
            quote.setText(testimonial.getQuote());
            name.setText(testimonial.getName());
            role.setText(testimonial.getRole());
            project.setText(testimonial.getProject());
            relatedWork.setText(testimonial.getRelatedWork());
            relatedWork.setVisibility(
                    testimonial.getRelatedWork().isEmpty() ? View.GONE : View.VISIBLE);
        }
    }
}
