package i;

import android.content.Context;
import android.os.PowerManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class u93 {
    static {
        qb1.m8389("WakeLocks");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final PowerManager.WakeLock m9463(Context context) {
        context.getClass();
        Object systemService = context.getApplicationContext().getSystemService("power");
        systemService.getClass();
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, "WorkManager: ProcessorForegroundLck");
        synchronized (v93.f15087) {
        }
        newWakeLock.getClass();
        return newWakeLock;
    }
}
