package i;

import android.graphics.drawable.Animatable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l6 extends bd3 {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ int f8814;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final Animatable f8815;

    public /* synthetic */ l6(Animatable animatable, int i2) {
        this.f8814 = i2;
        this.f8815 = animatable;
    }

    @Override // i.bd3
    /* renamed from: ۦۘۚ */
    public final void mo3782() {
        int i2 = this.f8814;
        Animatable animatable = this.f8815;
        if (i2 != 0) {
            ((u6) animatable).start();
        } else {
            animatable.start();
        }
    }

    @Override // i.bd3
    /* renamed from: ۦۘۛ */
    public final void mo3783() {
        int i2 = this.f8814;
        Animatable animatable = this.f8815;
        if (i2 != 0) {
            ((u6) animatable).stop();
        } else {
            animatable.stop();
        }
    }
}
