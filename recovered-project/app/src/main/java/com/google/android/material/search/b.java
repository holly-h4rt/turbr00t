package com.google.android.material.search;

import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchBarAnimationHelper;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements SearchBarAnimationHelper.OnLoadAnimationInvocation {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2103;

    public /* synthetic */ b(int i2) {
        this.f2103 = i2;
    }

    @Override // com.google.android.material.search.SearchBarAnimationHelper.OnLoadAnimationInvocation
    public final void invoke(SearchBar.OnLoadAnimationCallback onLoadAnimationCallback) {
        if (this.f2103 != 0) {
            onLoadAnimationCallback.onAnimationEnd();
        } else {
            onLoadAnimationCallback.onAnimationStart();
        }
    }
}
