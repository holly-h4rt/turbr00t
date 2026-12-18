package i;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class g1 extends AccessibilityNodeProvider {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final i1 f5871;

    public g1(i1 i1Var) {
        this.f5871 = i1Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
        f1 mo5968 = this.f5871.mo5968(i2);
        if (mo5968 == null) {
            return null;
        }
        return mo5968.f5306;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i2) {
        this.f5871.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i2) {
        f1 mo5967 = this.f5871.mo5967(i2);
        if (mo5967 == null) {
            return null;
        }
        return mo5967.f5306;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i2, int i3, Bundle bundle) {
        return this.f5871.mo5969(i2, i3, bundle);
    }
}
