package acr.browser.lightning.utils;

import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ResourceUtils {
    private ResourceUtils() {
    }

    public static int dimen(Context context, int i2) {
        return Math.round(context.getResources().getDimension(i2));
    }
}
