package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y73 extends lt2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f16622 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f16623 = 0;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ z73 f16624;

    public y73(z73 z73Var) {
        this.f16624 = z73Var;
    }

    @Override // i.f83
    public final void onAnimationEnd(View view) {
        int i2 = this.f16623 + 1;
        this.f16623 = i2;
        z73 z73Var = this.f16624;
        if (i2 == z73Var.f17179.size()) {
            f83 f83Var = z73Var.f17177;
            if (f83Var != null) {
                f83Var.onAnimationEnd(null);
            }
            this.f16623 = 0;
            this.f16622 = false;
            z73Var.f17175 = false;
        }
    }

    @Override // i.lt2, i.f83
    public final void onAnimationStart(View view) {
        if (this.f16622) {
            return;
        }
        this.f16622 = true;
        f83 f83Var = this.f16624.f17177;
        if (f83Var != null) {
            f83Var.onAnimationStart(null);
        }
    }
}
