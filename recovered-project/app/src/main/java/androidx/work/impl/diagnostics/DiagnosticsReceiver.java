package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import i.pc3;
import i.qb1;
import i.qe3;
import i.qs1;
import i.rs1;
import i.uh0;
import i.zc3;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f1731 = qb1.m8389("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            qb1.m8390().getClass();
            try {
                context.getClass();
                zc3 m10348 = zc3.m10348(context);
                List m8502 = qe3.m8502((rs1) new qs1(0, DiagnosticsWorker.class).m8696());
                if (m8502.isEmpty()) {
                    throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
                }
                new pc3(m10348, null, uh0.f14694, m8502, 0).m8171();
            } catch (IllegalStateException e) {
                qb1.m8390().m8393(f1731, "WorkManager is not initialized", e);
            }
        }
    }
}
