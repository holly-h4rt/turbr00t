package i;

import android.os.Build;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class ky {
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static /* synthetic */ int m6639() {
        int i2 = Build.VERSION.SDK_INT;
        return i2 < 36 ? i2 * 100000 : Build.VERSION.SDK_INT_FULL;
    }
}
