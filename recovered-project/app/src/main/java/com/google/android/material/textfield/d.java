package com.google.android.material.textfield;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2135;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EndIconDelegate f2136;

    public /* synthetic */ d(EndIconDelegate endIconDelegate, int i2) {
        this.f2135 = i2;
        this.f2136 = endIconDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2135;
        EndIconDelegate endIconDelegate = this.f2136;
        if (i2 != 0) {
            ((DropdownMenuEndIconDelegate) endIconDelegate).lambda$afterEditTextChanged$3();
        } else {
            ((ClearTextEndIconDelegate) endIconDelegate).lambda$tearDown$2();
        }
    }
}
