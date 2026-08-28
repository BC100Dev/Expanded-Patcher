package net.bc100dev.exppatch.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class AppBackgroundListenerService extends Service {

    @Override
    public void onCreate() {
        super.onCreate();
        // TODO: put up a server socket that other apps can connect into
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

}
