package acr.browser.lightning.fragment;

import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TabsFragment_MembersInjector implements pk1 {
    private final rz1 mBusProvider;

    private TabsFragment_MembersInjector(rz1 rz1Var) {
        this.mBusProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new TabsFragment_MembersInjector(rz1Var);
    }

    public static void injectMBus(TabsFragment tabsFragment, ol olVar) {
        tabsFragment.mBus = olVar;
    }

    public void injectMembers(TabsFragment tabsFragment) {
        injectMBus(tabsFragment, (ol) this.mBusProvider.get());
    }
}
