package com.google.android.gms.common.util;

import android.os.SystemClock;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface Clock {
    default long currentThreadTimeMillis() {
        return SystemClock.currentThreadTimeMillis();
    }

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();
}
