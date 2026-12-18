package acr.browser.lightning.utils;

import i.ol;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ProxyUtils_Factory implements rz1 {
    private final rz1 mBusProvider;

    private ProxyUtils_Factory(rz1 rz1Var) {
        this.mBusProvider = rz1Var;
    }

    public static ProxyUtils_Factory create(rz1 rz1Var) {
        return new ProxyUtils_Factory(rz1Var);
    }

    public static ProxyUtils newInstance() {
        return new ProxyUtils();
    }

    @Override // javax.inject.Provider
    public ProxyUtils get() {
        ProxyUtils newInstance = newInstance();
        ProxyUtils_MembersInjector.injectMBus(newInstance, (ol) this.mBusProvider.get());
        return newInstance;
    }
}
