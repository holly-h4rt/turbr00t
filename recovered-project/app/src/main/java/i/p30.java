package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p30 extends mo0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ mo0 f11488;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ androidx.fragment.app.g f11489;

    public p30(androidx.fragment.app.g gVar, mo0 mo0Var) {
        this.f11489 = gVar;
        this.f11488 = mo0Var;
    }

    @Override // i.mo0
    /* renamed from: ۦۖۨ */
    public final View mo2311(int i2) {
        mo0 mo0Var = this.f11488;
        return mo0Var.mo2312() ? mo0Var.mo2311(i2) : this.f11489.onFindViewById(i2);
    }

    @Override // i.mo0
    /* renamed from: ۦۖ۬ */
    public final boolean mo2312() {
        return this.f11488.mo2312() || this.f11489.onHasView();
    }
}
