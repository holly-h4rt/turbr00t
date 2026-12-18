package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TintContextWrapper extends ContextWrapper {
    private TintContextWrapper(Context context) {
        super(context);
    }

    public static Context wrap(Context context) {
        return context;
    }
}
