package com.google.android.material.search;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2112;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SearchViewAnimationHelper f2113;

    public /* synthetic */ e(SearchViewAnimationHelper searchViewAnimationHelper, int i2) {
        this.f2112 = i2;
        this.f2113 = searchViewAnimationHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2112;
        SearchViewAnimationHelper searchViewAnimationHelper = this.f2113;
        if (i2 == 0) {
            searchViewAnimationHelper.hide();
        } else if (i2 != 1) {
            SearchViewAnimationHelper.m3058(searchViewAnimationHelper);
        } else {
            SearchViewAnimationHelper.m3059(searchViewAnimationHelper);
        }
    }
}
