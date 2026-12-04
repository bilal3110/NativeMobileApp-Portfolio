package com.bilal.portfolio.fragments;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bilal.portfolio.activities.Destination;
import com.bilal.portfolio.activities.MainActivity;
import com.bilal.portfolio.activities.ProjectDetailActivity;
import com.bilal.portfolio.repository.PortfolioRepository;

/**
 * Shared behaviour for every screen of the portfolio.
 */
public abstract class BaseFragment extends Fragment {

    protected PortfolioRepository repository() {
        return PortfolioRepository.getInstance(requireContext());
    }

    /**
     * Opens a destination. Primary destinations switch the bottom navigation,
     * secondary destinations are pushed onto the back stack.
     */
    protected void navigateTo(Destination destination) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).navigateTo(destination);
        }
    }

    /** Opens the detail screen of a project. */
    protected void openProject(long projectId) {
        ProjectDetailActivity.start(requireContext(), projectId);
    }

    /** @return true when the fragment still has a view to update. */
    protected boolean hasView() {
        View view = getView();
        return view != null && !isRemoving();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }
}
