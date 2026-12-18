package acr.browser.lightning.browser;

import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BrowserPresenter_MembersInjector implements pk1 {
    private final rz1 mEventBusProvider;

    private BrowserPresenter_MembersInjector(rz1 rz1Var) {
        this.mEventBusProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new BrowserPresenter_MembersInjector(rz1Var);
    }

    public static void injectMEventBus(BrowserPresenter browserPresenter, ol olVar) {
        browserPresenter.mEventBus = olVar;
    }

    public void injectMembers(BrowserPresenter browserPresenter) {
        injectMEventBus(browserPresenter, (ol) this.mEventBusProvider.get());
    }
}
