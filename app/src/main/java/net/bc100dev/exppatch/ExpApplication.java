package net.bc100dev.exppatch;

import android.app.Application;

public class ExpApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        setupNotificationChannels();
    }

    private void setupNotificationChannels() {
        // TODO: prepare
    }
}
