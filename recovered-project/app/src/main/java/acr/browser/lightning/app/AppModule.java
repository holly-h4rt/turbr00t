package acr.browser.lightning.app;

import android.app.Application;
import android.content.Context;
import i.ol;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AppModule {
    private final Application mApp;
    private final ol mBus = new ol();

    public AppModule(Application application) {
        this.mApp = application;
    }

    public Application provideApplication() {
        return this.mApp;
    }

    public ol provideBus() {
        return this.mBus;
    }

    public Context provideContext() {
        return this.mApp.getApplicationContext();
    }
}
