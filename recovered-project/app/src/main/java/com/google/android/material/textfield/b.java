package com.google.android.material.textfield;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2131;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EndIconDelegate f2132;

    public /* synthetic */ b(EndIconDelegate endIconDelegate, int i2) {
        this.f2131 = i2;
        this.f2132 = endIconDelegate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.f2131;
        EndIconDelegate endIconDelegate = this.f2132;
        if (i2 != 0) {
            DropdownMenuEndIconDelegate.m3085((DropdownMenuEndIconDelegate) endIconDelegate, view, z);
        } else {
            ClearTextEndIconDelegate.m3080((ClearTextEndIconDelegate) endIconDelegate, view, z);
        }
    }
}
