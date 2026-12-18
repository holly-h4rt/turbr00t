package androidx.fragment.app;

import android.view.View;
import i.f30;
import i.jk;
import i.mo0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class i extends mo0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Fragment f1160;

    public i(Fragment fragment) {
        this.f1160 = fragment;
    }

    @Override // i.mo0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View mo2311(int i2) {
        Fragment fragment = this.f1160;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i2);
        }
        jk.m6318(f30.m5291("Fragment ", fragment, " does not have a view"));
        return null;
    }

    @Override // i.mo0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean mo2312() {
        return this.f1160.mView != null;
    }
}
