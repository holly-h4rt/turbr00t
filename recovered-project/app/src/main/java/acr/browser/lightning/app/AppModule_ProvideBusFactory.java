package acr.browser.lightning.app;

import i.jk;
import i.ol;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AppModule_ProvideBusFactory implements rz1 {
    private final AppModule module;

    private AppModule_ProvideBusFactory(AppModule appModule) {
        this.module = appModule;
    }

    public static AppModule_ProvideBusFactory create(AppModule appModule) {
        return new AppModule_ProvideBusFactory(appModule);
    }

    public static ol provideBus(AppModule appModule) {
        ol provideBus = appModule.provideBus();
        if (provideBus != null) {
            return provideBus;
        }
        jk.m6313("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // javax.inject.Provider
    public ol get() {
        return provideBus(this.module);
    }
}
