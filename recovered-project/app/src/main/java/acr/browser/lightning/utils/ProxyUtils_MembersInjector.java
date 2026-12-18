package acr.browser.lightning.utils;

import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ProxyUtils_MembersInjector implements pk1 {
    private final rz1 mBusProvider;

    private ProxyUtils_MembersInjector(rz1 rz1Var) {
        this.mBusProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new ProxyUtils_MembersInjector(rz1Var);
    }

    public static void injectMBus(ProxyUtils proxyUtils, ol olVar) {
        proxyUtils.mBus = olVar;
    }

    public void injectMembers(ProxyUtils proxyUtils) {
        injectMBus(proxyUtils, (ol) this.mBusProvider.get());
    }
}
