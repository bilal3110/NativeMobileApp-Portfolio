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
import com.bilal.portfolio.config.ExternalLinks;
import com.bilal.portfolio.models.ContactChannel;
import com.bilal.portfolio.models.Profile;
import com.bilal.portfolio.repository.PortfolioRepository;
import com.bilal.portfolio.util.ExternalActions;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * The contact screen: every actionable way to reach Bilal.
 */
public class ContactFragment extends BaseFragment {

    private LinearLayout detailsContainer;
    private LinearLayout profilesContainer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_contact, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        detailsContainer = view.findViewById(R.id.contact_details_container);
        profilesContainer = view.findViewById(R.id.contact_profiles_container);

        view.findViewById(R.id.contact_action_email).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendEmail();
            }
        });
        view.findViewById(R.id.contact_action_whatsapp).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openWhatsApp();
            }
        });
        view.findViewById(R.id.contact_action_copy).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyEmail();
            }
        });

        loadChannels();
    }

    private void loadChannels() {
        repository().loadContactChannels(
                new PortfolioRepository.DataCallback<List<ContactChannel>>() {
                    @Override
                    public void onSuccess(List<ContactChannel> channels) {
                        if (!hasView()) {
                            return;
                        }
                        detailsContainer.removeAllViews();
                        profilesContainer.removeAllViews();
                        LayoutInflater inflater = LayoutInflater.from(requireContext());
                        for (ContactChannel channel : channels) {
                            boolean isProfile =
                                    channel.getType().equals(ContactChannel.TYPE_PROFILE);
                            LinearLayout parent = isProfile ? profilesContainer : detailsContainer;
                            View row = inflater.inflate(R.layout.item_contact_channel, parent, false);
                            bindChannel(row, channel);
                            parent.addView(row);
                        }
                    }

                    @Override
                    public void onError(Exception error) {
                        showMessage(R.string.state_error_body);
                    }
                });
    }

    private void bindChannel(View row, final ContactChannel channel) {
        ((TextView) row.findViewById(R.id.channel_label)).setText(channel.getLabel());
        ((TextView) row.findViewById(R.id.channel_value)).setText(channel.getValue());
        ((ImageView) row.findViewById(R.id.channel_icon)).setImageResource(channel.getIconRes());

        ImageView actionIcon = row.findViewById(R.id.channel_action_icon);
        if (!channel.isActionable()) {
            actionIcon.setVisibility(View.GONE);
            row.setClickable(false);
            row.setFocusable(false);
            return;
        }
        actionIcon.setVisibility(View.VISIBLE);
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openChannel(channel);
            }
        });
    }

    private void openChannel(ContactChannel channel) {
        if (channel.isEmail()) {
            sendEmail();
            return;
        }
        if (channel.getType().equals(ContactChannel.TYPE_WHATSAPP)) {
            openWhatsApp();
            return;
        }
        String url = ExternalLinks.resolve(requireContext(), channel.getLinkKey());
        if (url.isEmpty()) {
            showMessage(R.string.contact_error_link);
            return;
        }
        if (!ExternalActions.openUrl(requireContext(), url)) {
            showMessage(R.string.contact_error_no_app);
        }
    }

    private void sendEmail() {
        repository().loadProfile(new PortfolioRepository.DataCallback<Profile>() {
            @Override
            public void onSuccess(Profile profile) {
                if (!hasView()) {
                    return;
                }
                if (!ExternalActions.openEmail(requireContext(), profile.getEmail())) {
                    showMessage(R.string.contact_error_no_app);
                }
            }

            @Override
            public void onError(Exception error) {
                showMessage(R.string.state_error_body);
            }
        });
    }

    private void openWhatsApp() {
        String url = ExternalLinks.resolve(requireContext(), "link_whatsapp");
        if (url.isEmpty() || !ExternalActions.openUrl(requireContext(), url)) {
            showMessage(R.string.contact_error_no_app);
        }
    }

    private void copyEmail() {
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
