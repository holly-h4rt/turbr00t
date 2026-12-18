package com.google.android.material.textfield;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2129;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EndIconDelegate f2130;

    public /* synthetic */ a(EndIconDelegate endIconDelegate, int i2) {
        this.f2129 = i2;
        this.f2130 = endIconDelegate;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f2129;
        EndIconDelegate endIconDelegate = this.f2130;
        if (i2 == 0) {
            ((ClearTextEndIconDelegate) endIconDelegate).lambda$new$0(view);
        } else if (i2 != 1) {
            PasswordToggleEndIconDelegate.m3092((PasswordToggleEndIconDelegate) endIconDelegate, view);
        } else {
            ((DropdownMenuEndIconDelegate) endIconDelegate).lambda$new$0(view);
        }
    }
}
