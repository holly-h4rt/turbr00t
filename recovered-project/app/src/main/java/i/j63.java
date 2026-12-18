package i;

import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class j63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Method f7618 = null;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static float m6195(ViewConfiguration viewConfiguration, Context context) {
        if (f7618 != null) {
            try {
                return ((Integer) r0.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }
}
