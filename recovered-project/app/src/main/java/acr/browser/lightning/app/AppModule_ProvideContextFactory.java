package acr.browser.lightning.app;

import android.content.Context;
import i.jk;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AppModule_ProvideContextFactory implements rz1 {
    private final AppModule module;

    private AppModule_ProvideContextFactory(AppModule appModule) {
        this.module = appModule;
    }

    public static AppModule_ProvideContextFactory create(AppModule appModule) {
        return new AppModule_ProvideContextFactory(appModule);
    }

    public static Context provideContext(AppModule appModule) {
        Context provideContext = appModule.provideContext();
        if (provideContext != null) {
            return provideContext;
        }
        jk.m6313("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // javax.inject.Provider
    public Context get() {
        return provideContext(this.module);
    }
}
