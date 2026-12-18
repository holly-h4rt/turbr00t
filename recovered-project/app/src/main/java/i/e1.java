package i;

import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class e1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f4775;

    public /* synthetic */ e1(Object obj) {
        this.f4775 = obj;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static e1 m5015(int i2, int i3, int i4, boolean z) {
        return new e1(AccessibilityNodeInfo.CollectionInfo.obtain(i2, i3, z, i4));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static e1 m5016(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        return new e1(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, i4, i5, z, z2));
    }
}
