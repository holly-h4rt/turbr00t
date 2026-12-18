package i;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class xf2 extends l32 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ yf2 f16264;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f16265 = false;

    public xf2(yf2 yf2Var) {
        this.f16264 = yf2Var;
    }

    @Override // i.l32
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 0 && this.f16265) {
            this.f16265 = false;
            this.f16264.snapToTargetExistingView();
        }
    }

    @Override // i.l32
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.f16265 = true;
    }
}
