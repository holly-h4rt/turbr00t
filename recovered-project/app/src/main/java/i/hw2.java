package i;

import android.content.Context;
import android.graphics.Typeface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class hw2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final df2 f6903 = new df2(0);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static Typeface m5958(Context context, String str) {
        Typeface createFromAsset;
        df2 df2Var = f6903;
        synchronized (df2Var) {
            if (df2Var.containsKey(str)) {
                createFromAsset = (Typeface) df2Var.get(str);
            } else {
                try {
                    createFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/".concat(str));
                    df2Var.put(str, createFromAsset);
                } catch (RuntimeException unused) {
                    return null;
                }
            }
        }
        return createFromAsset;
    }
}
