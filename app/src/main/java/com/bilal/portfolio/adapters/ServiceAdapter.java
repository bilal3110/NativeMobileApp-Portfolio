package com.bilal.portfolio.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bilal.portfolio.R;
import com.bilal.portfolio.models.Service;
import com.bilal.portfolio.ui.view.ExpandableSectionView;

import java.util.ArrayList;
import java.util.List;

/**
 * Shows the service offerings with their deliverables.
 */
public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {

    private final List<Service> services = new ArrayList<>();

    public void submitList(List<Service> newServices) {
        services.clear();
        if (newServices != null) {
            services.addAll(newServices);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(services.get(position));
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView title;
        private final TextView summary;
        private final ExpandableSectionView deliverablesSection;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.service_title);
            summary = itemView.findViewById(R.id.service_summary);
            deliverablesSection = itemView.findViewById(R.id.service_deliverables_section);
        }

        void bind(Service service) {
            title.setText(service.getTitle());
            summary.setText(service.getSummary());
            deliverablesSection.setTitle(
                    itemView.getContext().getString(R.string.services_deliverables_label));
            deliverablesSection.setContent(buildDeliverables(service.getDeliverables()));
        }

        private View buildDeliverables(List<String> deliverables) {
            LinearLayout container = new LinearLayout(itemView.getContext());
            container.setOrientation(LinearLayout.VERTICAL);
            LayoutInflater inflater = LayoutInflater.from(itemView.getContext());
            for (String deliverable : deliverables) {
                View row = inflater.inflate(R.layout.item_value_row, container, false);
                TextView text = row.findViewById(R.id.value_text);
                text.setText(deliverable);
                container.addView(row);
            }
            return container;
        }
    }
}
