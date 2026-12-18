package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;

/* compiled from: RBMods */
@Module
/* loaded from: classes2.dex */
public abstract class TimeModule {
    @Provides
    public static Clock eventClock() {
        return new WallTimeClock();
    }

    @Provides
    public static Clock uptimeClock() {
        return new UptimeClock();
    }
}
