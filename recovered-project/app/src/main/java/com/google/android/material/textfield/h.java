package com.google.android.material.textfield;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements CheckableImageButton.OnFocusableChangedListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f2140;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2141;

    public /* synthetic */ h(LinearLayout linearLayout, int i2) {
        this.f2141 = i2;
        this.f2140 = linearLayout;
    }

    @Override // com.google.android.material.internal.CheckableImageButton.OnFocusableChangedListener
    public final void onFocusableChanged(View view, boolean z) {
        int i2 = this.f2141;
        LinearLayout linearLayout = this.f2140;
        if (i2 == 0) {
            ((EndCompoundLayout) linearLayout).lambda$new$0(view, z);
        } else if (i2 != 1) {
            StartCompoundLayout.m3093((StartCompoundLayout) linearLayout, view, z);
        } else {
            ((EndCompoundLayout) linearLayout).lambda$new$1(view, z);
        }
    }
}
