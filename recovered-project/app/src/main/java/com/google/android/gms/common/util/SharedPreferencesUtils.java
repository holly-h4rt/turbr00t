package com.google.android.gms.common.util;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedPreferencesUtils {
    private SharedPreferencesUtils() {
    }

    public static void publishWorldReadableSharedPreferences(Context context, SharedPreferences.Editor editor, String str) {
        throw new IllegalStateException("world-readable shared preferences should only be used by apk");
    }
}
