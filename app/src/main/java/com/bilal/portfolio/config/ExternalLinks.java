package com.bilal.portfolio.config;

import android.content.Context;

import com.bilal.portfolio.R;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Single configuration location for every external URL used by the app.
 *
 * <p>Links are declared in {@code res/values/links.xml} and referenced by key
 * so that a URL is never duplicated and a link that is not configured simply
 * has no action attached to it.</p>
 */
public final class ExternalLinks {

    private static final Map<String, Integer> LINK_RESOURCES;

    static {
        Map<String, Integer> resources = new HashMap<>();
        resources.put("link_github_profile", R.string.link_github_profile);
        resources.put("link_linkedin_profile", R.string.link_linkedin_profile);
        resources.put("link_instagram_profile", R.string.link_instagram_profile);
        resources.put("link_portfolio_site", R.string.link_portfolio_site);
        resources.put("link_x_profile", R.string.link_x_profile);
        resources.put("link_whatsapp", R.string.link_whatsapp);
        resources.put("link_project_visitor_ghost", R.string.link_project_visitor_ghost);
        resources.put("link_project_partsfinder", R.string.link_project_partsfinder);
        resources.put("link_project_cashpot", R.string.link_project_cashpot);
        resources.put("link_project_stockpilot", R.string.link_project_stockpilot);
        LINK_RESOURCES = Collections.unmodifiableMap(resources);
    }

    private ExternalLinks() {
    }

    /**
     * Resolves a link key to its URL.
     *
     * @return the URL, or an empty string when the key is unknown or the link
     *         is not configured
     */
    public static String resolve(Context context, String linkKey) {
        if (linkKey == null) {
            return "";
        }
        Integer resourceId = LINK_RESOURCES.get(linkKey);
        if (resourceId == null) {
            return "";
        }
        String url = context.getString(resourceId);
        return url == null ? "" : url.trim();
    }

    /** @return true when the link key resolves to a usable URL. */
    public static boolean isAvailable(Context context, String linkKey) {
        return !resolve(context, linkKey).isEmpty();
    }
}
