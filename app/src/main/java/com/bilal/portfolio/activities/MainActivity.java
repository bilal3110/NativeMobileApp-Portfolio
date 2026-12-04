package com.bilal.portfolio.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.bilal.portfolio.R;
import com.bilal.portfolio.fragments.AboutFragment;
import com.bilal.portfolio.fragments.ApproachFragment;
import com.bilal.portfolio.fragments.ContactFragment;
import com.bilal.portfolio.fragments.ExperienceFragment;
import com.bilal.portfolio.fragments.HomeFragment;
import com.bilal.portfolio.fragments.ProjectsFragment;
import com.bilal.portfolio.fragments.ServicesFragment;
import com.bilal.portfolio.fragments.SkillsFragment;
import com.bilal.portfolio.fragments.TestimonialsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_SELECTED_TAB = "state_selected_tab";

    private FrameLayout fragmentContainer;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        fragmentContainer = findViewById(R.id.fragment_container);
        bottomNavigation = findViewById(R.id.bottom_navigation);

        applyWindowInsets();

        bottomNavigation.setOnItemSelectedListener(item -> {
            Destination destination = Destination.fromMenuId(item.getItemId());
            if (destination != null) {
                showPrimary(destination);
            }
            return true;
        });

        getSupportFragmentManager().addOnBackStackChangedListener(this::updateBottomNavigationVisibility);

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
            showPrimary(Destination.HOME);
        } else {
            int selectedTab = savedInstanceState.getInt(STATE_SELECTED_TAB, R.id.nav_home);
            bottomNavigation.setSelectedItemId(selectedTab);
            showPrimary(Destination.fromMenuId(selectedTab) == null
                    ? Destination.HOME : Destination.fromMenuId(selectedTab));
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SELECTED_TAB, bottomNavigation.getSelectedItemId());
    }

    /**
     * Routes to a destination, either by switching the bottom navigation or
     * by pushing a secondary screen.
     */
    public void navigateTo(Destination destination) {
        if (destination == null) {
            return;
        }
        if (destination.isPrimary()) {
            bottomNavigation.setSelectedItemId(destination.getMenuId());
            showPrimary(destination);
        } else {
            openSecondary(destination);
        }
    }

    private void showPrimary(Destination destination) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.isStateSaved() || fragmentManager.getBackStackEntryCount() > 0) {
            return;
        }
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        for (Destination primary : Destination.values()) {
            if (!primary.isPrimary()) {
                continue;
            }
            Fragment existing = fragmentManager.findFragmentByTag(primary.getTag());
            if (existing != null && existing.isAdded()) {
                transaction.hide(existing);
            }
        }
        Fragment target = fragmentManager.findFragmentByTag(destination.getTag());
        if (target == null) {
            transaction.add(R.id.fragment_container, createFragment(destination), destination.getTag());
        } else {
            transaction.show(target);
        }
        transaction.commitNow();
    }

    private void openSecondary(Destination destination) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.isStateSaved()) {
            return;
        }
        Fragment existing = fragmentManager.findFragmentByTag(destination.getTag());
        if (existing != null && existing.isAdded()) {
            return;
        }
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        for (Destination primary : Destination.values()) {
            if (!primary.isPrimary()) {
                continue;
            }
            Fragment fragment = fragmentManager.findFragmentByTag(primary.getTag());
            if (fragment != null && fragment.isAdded() && !fragment.isHidden()) {
                transaction.hide(fragment);
            }
        }
        transaction.add(R.id.fragment_container, createFragment(destination), destination.getTag());
        transaction.addToBackStack(destination.getTag());
        transaction.commit();
    }

    private Fragment createFragment(Destination destination) {
        switch (destination) {
            case ABOUT:
                return new AboutFragment();
            case PROJECTS:
                return new ProjectsFragment();
            case SKILLS:
                return new SkillsFragment();
            case CONTACT:
                return new ContactFragment();
            case EXPERIENCE:
                return new ExperienceFragment();
            case SERVICES:
                return new ServicesFragment();
            case APPROACH:
                return new ApproachFragment();
            case TESTIMONIALS:
                return new TestimonialsFragment();
            case HOME:
            default:
                return new HomeFragment();
        }
    }

    private void updateBottomNavigationVisibility() {
        boolean secondaryOpen = getSupportFragmentManager().getBackStackEntryCount() > 0;
        bottomNavigation.setVisibility(secondaryOpen ? View.GONE : View.VISIBLE);
    }

    private void applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_root),
                (view, insets) -> {
                    Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout());
                    fragmentContainer.setPadding(0, bars.top, 0, 0);
                    bottomNavigation.setPadding(bottomNavigation.getPaddingLeft(),
                            bottomNavigation.getPaddingTop(),
                            bottomNavigation.getPaddingRight(), bars.bottom);
                    return insets;
                });
    }
}
