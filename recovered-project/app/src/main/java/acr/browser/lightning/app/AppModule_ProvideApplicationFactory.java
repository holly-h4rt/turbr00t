package acr.browser.lightning.app;

import android.app.Application;
import i.jk;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AppModule_ProvideApplicationFactory implements rz1 {
    private final AppModule module;

    private AppModule_ProvideApplicationFactory(AppModule appModule) {
        this.module = appModule;
    }

    public static AppModule_ProvideApplicationFactory create(AppModule appModule) {
        return new AppModule_ProvideApplicationFactory(appModule);
    }

    public static Application provideApplication(AppModule appModule) {
        Application provideApplication = appModule.provideApplication();
        if (provideApplication != null) {
            return provideApplication;
        }
        jk.m6313("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // javax.inject.Provider
    public Application get() {
        return provideApplication(this.module);
    }
}
