package i;

import acr.browser.lightning.search.SuggestionsAdapter;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class bk2 implements z1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3311;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SuggestionsAdapter f3312;

    public /* synthetic */ bk2(SuggestionsAdapter suggestionsAdapter, int i2) {
        this.f3311 = i2;
        this.f3312 = suggestionsAdapter;
    }

    @Override // i.z1
    public final void onSubscribe(uj2 uj2Var) {
        int i2 = this.f3311;
        SuggestionsAdapter suggestionsAdapter = this.f3312;
        hr1 hr1Var = (hr1) uj2Var;
        if (i2 != 0) {
            suggestionsAdapter.lambda$refreshBookmarks$0(hr1Var);
        } else {
            suggestionsAdapter.lambda$clearSuggestions$2(hr1Var);
        }
    }
}
