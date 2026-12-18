package i;

import android.os.Trace;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gs2 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m5697(int i2, String str) {
        Trace.endAsyncSection(str, i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5698(int i2, String str) {
        Trace.beginAsyncSection(str, i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m5699() {
        return Trace.isEnabled();
    }
}
