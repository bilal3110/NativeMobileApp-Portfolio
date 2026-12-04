package com.bilal.portfolio.util;

import android.os.Handler;
import android.os.Looper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Small helper that keeps database work off the main thread and delivers
 * results back on it.
 */
public final class AppExecutors {

    private static final ExecutorService DATABASE_EXECUTOR = Executors.newSingleThreadExecutor();
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());

    private AppExecutors() {
    }

    /** Runs a background task on the shared database executor. */
    public static void execute(Runnable task) {
        DATABASE_EXECUTOR.execute(task);
    }

    /** Posts a runnable to the main thread. */
    public static void runOnMainThread(Runnable task) {
        MAIN_HANDLER.post(task);
    }
}
