package i;

import acr.browser.lightning.activity.TabsManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class rl2 implements z1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12961;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TabsManager f12962;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f12963;

    public /* synthetic */ rl2(TabsManager tabsManager, int i2, int i3) {
        this.f12961 = i3;
        this.f12962 = tabsManager;
        this.f12963 = i2;
    }

    @Override // i.z1
    public final void onSubscribe(uj2 uj2Var) {
        int i2 = this.f12961;
        int i3 = this.f12963;
        TabsManager tabsManager = this.f12962;
        hr1 hr1Var = (hr1) uj2Var;
        if (i2 != 0) {
            tabsManager.lambda$restoreState$2(i3, hr1Var);
        } else {
            tabsManager.lambda$restoreIncognitoSavedTabs$1(i3, hr1Var);
        }
    }
}
