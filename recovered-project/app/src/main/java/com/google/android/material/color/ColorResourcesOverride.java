package com.google.android.material.color;

import android.content.Context;
import android.os.Build;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface ColorResourcesOverride {
    static ColorResourcesOverride getInstance() {
        int i2 = Build.VERSION.SDK_INT;
        if ((30 > i2 || i2 > 33) && i2 < 34) {
            return null;
        }
        return ResourcesLoaderColorResourcesOverride.getInstance();
    }

    boolean applyIfPossible(Context context, Map<Integer, Integer> map);

    Context wrapContextIfPossible(Context context, Map<Integer, Integer> map);
}
