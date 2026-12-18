package acr.browser.lightning.fragment;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.fragment.BookmarksFragment;
import acr.browser.lightning.fragment.TabsFragment;
import i.m01;
import i.n01;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements m01 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f413;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f414;

    public /* synthetic */ b(Object obj, int i2) {
        this.f413 = i2;
        this.f414 = obj;
    }

    @Override // i.m01
    /* renamed from: ۦۖ۠ */
    public final void mo1158(int i2, int i3, n01 n01Var) {
        int i4 = this.f413;
        Object obj = this.f414;
        if (i4 != 0) {
            ((TabsFragment) obj).lambda$onClick$0(i2, i3, (TabsFragment.TabHolder) n01Var);
        } else {
            ((BookmarksFragment.AnonymousClass4) obj).lambda$onSuccess2$0(i2, i3, (BookMarkItem) n01Var);
        }
    }
}
