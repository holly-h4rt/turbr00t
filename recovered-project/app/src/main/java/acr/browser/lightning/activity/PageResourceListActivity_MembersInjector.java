package acr.browser.lightning.activity;

import acr.browser.lightning.utils.AdBlock;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PageResourceListActivity_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;
    private final rz1 mEventBusProvider;

    private PageResourceListActivity_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mEventBusProvider = rz1Var;
        this.mAdBlockProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new PageResourceListActivity_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMAdBlock(PageResourceListActivity pageResourceListActivity, AdBlock adBlock) {
        pageResourceListActivity.mAdBlock = adBlock;
    }

    public static void injectMEventBus(PageResourceListActivity pageResourceListActivity, ol olVar) {
        pageResourceListActivity.mEventBus = olVar;
    }

    public void injectMembers(PageResourceListActivity pageResourceListActivity) {
        injectMEventBus(pageResourceListActivity, (ol) this.mEventBusProvider.get());
        injectMAdBlock(pageResourceListActivity, (AdBlock) this.mAdBlockProvider.get());
    }
}
