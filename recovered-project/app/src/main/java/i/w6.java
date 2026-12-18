package i;

import android.animation.ValueAnimator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w6 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ y6 f15575;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public v6 f15576;

    public w6(y6 y6Var) {
        this.f15575 = y6Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9773() {
        boolean unregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f15576);
        this.f15576 = null;
        return unregisterDurationScaleChangeListener;
    }
}
