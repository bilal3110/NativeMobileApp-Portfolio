package com.bilal.portfolio.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Owns the local portfolio database.
 *
 * <p>The database is created and seeded the first time the app runs, which
 * keeps the whole portfolio usable offline with no network dependency.</p>
 */
public class PortfolioDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "portfolio.db";
    private static final int DATABASE_VERSION = 1;

    private static volatile PortfolioDatabase instance;

    private final Context appContext;

    private PortfolioDatabase(Context context) {
        super(context.getApplicationContext(), DATABASE_NAME, null, DATABASE_VERSION);
        this.appContext = context.getApplicationContext();
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    public static PortfolioDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (PortfolioDatabase.class) {
                if (instance == null) {
                    instance = new PortfolioDatabase(context);
                }
            }
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        PortfolioSchema.create(db);
        PortfolioSeeder.seed(appContext, db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        PortfolioSchema.drop(db);
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        PortfolioSchema.drop(db);
        onCreate(db);
    }
}
