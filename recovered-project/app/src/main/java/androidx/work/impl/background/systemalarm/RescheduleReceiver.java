package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import i.qb1;
import i.zc3;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f1725 = qb1.m8389("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        qb1 m8390 = qb1.m8390();
        Objects.toString(intent);
        m8390.getClass();
        try {
            zc3 m10348 = zc3.m10348(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (zc3.f17241) {
                BroadcastReceiver.PendingResult pendingResult = m10348.f17247;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                m10348.f17247 = goAsync;
                if (m10348.f17250) {
                    goAsync.finish();
                    m10348.f17247 = null;
                }
            }
        } catch (IllegalStateException e) {
            qb1.m8390().m8393(f1725, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
