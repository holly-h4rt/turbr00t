package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e63 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m5081(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i2, i3);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static View.AccessibilityDelegate m5082(View view) {
        return view.getAccessibilityDelegate();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m5083(View view, List<Rect> list) {
        view.setSystemGestureExclusionRects(list);
    }
}
