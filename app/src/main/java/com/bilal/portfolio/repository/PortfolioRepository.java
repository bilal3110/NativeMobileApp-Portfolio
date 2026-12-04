package com.bilal.portfolio.repository;

import android.content.Context;

import com.bilal.portfolio.data.ContentDao;
import com.bilal.portfolio.data.ExperienceDao;
import com.bilal.portfolio.data.PortfolioContract;
import com.bilal.portfolio.data.PortfolioDatabase;
import com.bilal.portfolio.data.ProjectDao;
import com.bilal.portfolio.data.SkillDao;
import com.bilal.portfolio.models.ApproachPrinciple;
import com.bilal.portfolio.models.ContactChannel;
import com.bilal.portfolio.models.EducationEntry;
import com.bilal.portfolio.models.Experience;
import com.bilal.portfolio.models.Profile;
import com.bilal.portfolio.models.Project;
import com.bilal.portfolio.models.QuickFact;
import com.bilal.portfolio.models.Service;
import com.bilal.portfolio.models.SkillGroup;
import com.bilal.portfolio.models.Testimonial;
import com.bilal.portfolio.util.AppExecutors;

import java.util.List;
import java.util.concurrent.Callable;

/**
 * Central data-access facade for the portfolio.
 *
 * <p>Screens never talk to the DAOs directly; they ask the repository for
 * the content they need and receive it on the main thread.</p>
 */
public class PortfolioRepository {

    /** Delivers a loaded result, or the failure that prevented it. */
    public interface DataCallback<T> {
        void onSuccess(T data);

        void onError(Exception error);
    }

    private static volatile PortfolioRepository instance;

    private final ProjectDao projectDao;
    private final SkillDao skillDao;
    private final ExperienceDao experienceDao;
    private final ContentDao contentDao;

    private PortfolioRepository(Context context) {
        PortfolioDatabase database = PortfolioDatabase.getInstance(context);
        this.projectDao = new ProjectDao(database);
        this.skillDao = new SkillDao(database);
        this.experienceDao = new ExperienceDao(database);
        this.contentDao = new ContentDao(database);
    }

    public static PortfolioRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (PortfolioRepository.class) {
                if (instance == null) {
                    instance = new PortfolioRepository(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    public void loadProfile(DataCallback<Profile> callback) {
        load(new Callable<Profile>() {
            @Override
            public Profile call() {
                return contentDao.findProfile();
            }
        }, callback);
    }

    public void loadQuickFacts(DataCallback<List<QuickFact>> callback) {
        load(new Callable<List<QuickFact>>() {
            @Override
            public List<QuickFact> call() {
                return contentDao.findQuickFacts();
            }
        }, callback);
    }

    public void loadValues(DataCallback<List<String>> callback) {
        load(new Callable<List<String>>() {
            @Override
            public List<String> call() {
                return contentDao.findValues();
            }
        }, callback);
    }

    public void loadEducation(DataCallback<List<EducationEntry>> callback) {
        load(new Callable<List<EducationEntry>>() {
            @Override
            public List<EducationEntry> call() {
                return contentDao.findEducation();
            }
        }, callback);
    }

    public void loadApproachPrinciples(DataCallback<List<ApproachPrinciple>> callback) {
        load(new Callable<List<ApproachPrinciple>>() {
            @Override
            public List<ApproachPrinciple> call() {
                return contentDao.findApproachPrinciples();
            }
        }, callback);
    }

    public void loadFeaturedProjects(DataCallback<List<Project>> callback) {
        load(new Callable<List<Project>>() {
            @Override
            public List<Project> call() {
                return projectDao.findFeaturedProjects();
            }
        }, callback);
    }

    /**
     * Loads the primary project cards for a category filter.
     */
    public void loadProjects(final String filterKey, DataCallback<List<Project>> callback) {
        load(new Callable<List<Project>>() {
            @Override
            public List<Project> call() {
                return projectDao.findProjects(filterKey, false);
            }
        }, callback);
    }

    /**
     * Loads the secondary "more projects" list for a category filter.
     */
    public void loadCompactProjects(final String filterKey, DataCallback<List<Project>> callback) {
        load(new Callable<List<Project>>() {
            @Override
            public List<Project> call() {
                return projectDao.findProjects(filterKey, true);
            }
        }, callback);
    }

    public void loadProject(final long projectId, DataCallback<Project> callback) {
        load(new Callable<Project>() {
            @Override
            public Project call() {
                return projectDao.findProjectById(projectId);
            }
        }, callback);
    }

    public void loadSkillGroups(DataCallback<List<SkillGroup>> callback) {
        load(new Callable<List<SkillGroup>>() {
            @Override
            public List<SkillGroup> call() {
                return skillDao.findSkillGroups();
            }
        }, callback);
    }

    public void loadExperiences(DataCallback<List<Experience>> callback) {
        load(new Callable<List<Experience>>() {
            @Override
            public List<Experience> call() {
                return experienceDao.findExperiences();
            }
        }, callback);
    }

    public void loadServices(DataCallback<List<Service>> callback) {
        load(new Callable<List<Service>>() {
            @Override
            public List<Service> call() {
                return contentDao.findServices();
            }
        }, callback);
    }

    public void loadTestimonials(DataCallback<List<Testimonial>> callback) {
        load(new Callable<List<Testimonial>>() {
            @Override
            public List<Testimonial> call() {
                return contentDao.findTestimonials();
            }
        }, callback);
    }

    public void loadContactChannels(DataCallback<List<ContactChannel>> callback) {
        load(new Callable<List<ContactChannel>>() {
            @Override
            public List<ContactChannel> call() {
                return contentDao.findContactChannels();
            }
        }, callback);
    }

    /** Convenience filter key for "show every project". */
    public String allFilterKey() {
        return PortfolioContract.FILTER_ALL;
    }

    private <T> void load(final Callable<T> loader, final DataCallback<T> callback) {
        AppExecutors.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    final T result = loader.call();
                    AppExecutors.runOnMainThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onSuccess(result);
                        }
                    });
                } catch (final Exception error) {
                    AppExecutors.runOnMainThread(new Runnable() {
                        @Override
                        public void run() {
                            callback.onError(error);
                        }
                    });
                }
            }
        });
    }
}
