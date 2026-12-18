package com.google.android.datatransport.runtime.time;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class WallTimeClock implements Clock {
    @Override // com.google.android.datatransport.runtime.time.Clock
    public long getTime() {
        return System.currentTimeMillis();
    }
}
