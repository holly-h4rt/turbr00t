package i;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vh0 extends i1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ wh0 f15254;

    public vh0(wh0 wh0Var) {
        this.f15254 = wh0Var;
    }

    @Override // i.i1
    /* renamed from: ۦۖۨ */
    public final f1 mo5967(int i2) {
        wh0 wh0Var = this.f15254;
        int i3 = i2 == 2 ? wh0Var.mAccessibilityFocusedVirtualViewId : wh0Var.mKeyboardFocusedVirtualViewId;
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return mo5968(i3);
    }

    @Override // i.i1
    /* renamed from: ۦۖ۫ */
    public final f1 mo5968(int i2) {
        return new f1(AccessibilityNodeInfo.obtain(this.f15254.obtainAccessibilityNodeInfo(i2).f5306));
    }

    @Override // i.i1
    /* renamed from: ۦۖ۬ */
    public final boolean mo5969(int i2, int i3, Bundle bundle) {
        return this.f15254.performAction(i2, i3, bundle);
    }
}
