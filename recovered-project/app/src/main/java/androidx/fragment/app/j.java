package androidx.fragment.app;

import android.view.View;
import i.c81;
import i.i81;
import i.k81;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class j implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Fragment f1161;

    public j(Fragment fragment) {
        this.f1161 = fragment;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        View view;
        if (c81Var != c81.ON_STOP || (view = this.f1161.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
