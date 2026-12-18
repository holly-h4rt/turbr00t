package i;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class pe0 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static float m8179(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static EdgeEffect m8180(Context context, AttributeSet attributeSet) {
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static float m8181(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }
}
