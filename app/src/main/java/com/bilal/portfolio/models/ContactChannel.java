package com.bilal.portfolio.models;

/**
 * A contact channel: an email address, a messaging profile, or a piece of
 * information that is displayed without an action.
 */
public class ContactChannel {

    /** Channel kinds understood by the UI layer. */
    public static final String TYPE_EMAIL = "email";
    public static final String TYPE_WHATSAPP = "whatsapp";
    public static final String TYPE_LOCATION = "location";
    public static final String TYPE_REMOTE = "remote";
    public static final String TYPE_PROFILE = "profile";

    private final long id;
    private final String type;
    private final String label;
    private final String value;
    private final String linkKey;
    private final int iconRes;

    public ContactChannel(long id, String type, String label, String value,
                          String linkKey, int iconRes) {
        this.id = id;
        this.type = type;
        this.label = label;
        this.value = value;
        this.linkKey = linkKey;
        this.iconRes = iconRes;
    }

    public long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getLabel() {
        return label;
    }

    public String getValue() {
        return value;
    }

    public String getLinkKey() {
        return linkKey;
    }

    public int getIconRes() {
        return iconRes;
    }

    /** @return true when tapping the row should launch another app. */
    public boolean isActionable() {
        return TYPE_EMAIL.equals(type) || TYPE_WHATSAPP.equals(type) || TYPE_PROFILE.equals(type);
    }

    public boolean isEmail() {
        return TYPE_EMAIL.equals(type);
    }
}
