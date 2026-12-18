package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class d63 {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m4759(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m4760(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m4761(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m4762(View view) {
        return view.isAccessibilityHeading();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static CharSequence m4763(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m4764(View view) {
        return view.isScreenReaderFocusable();
    }
}
