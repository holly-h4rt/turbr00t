package i;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc3 implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ wc3 f15166;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ UUID f15167;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Context f15168;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ zn0 f15169;

    public /* synthetic */ vc3(wc3 wc3Var, UUID uuid, zn0 zn0Var, Context context) {
        this.f15166 = wc3Var;
        this.f15167 = uuid;
        this.f15169 = zn0Var;
        this.f15168 = context;
    }

    @Override // i.lq0
    public final Object invoke() {
        wc3 wc3Var = this.f15166;
        UUID uuid = this.f15167;
        zn0 zn0Var = this.f15169;
        Context context = this.f15168;
        String uuid2 = uuid.toString();
        jd3 m7538 = wc3Var.f15709.m7538(uuid2);
        if (m7538 == null || m7538.f7715.m10139()) {
            jk.m6318("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        } else {
            my1 my1Var = wc3Var.f15707;
            synchronized (my1Var.f9920) {
                qb1.m8390().getClass();
                de3 de3Var = (de3) my1Var.f9926.remove(uuid2);
                if (de3Var != null) {
                    if (my1Var.f9929 == null) {
                        PowerManager.WakeLock m9463 = u93.m9463(my1Var.f9928);
                        my1Var.f9929 = m9463;
                        m9463.acquire();
                    }
                    my1Var.f9922.put(uuid2, de3Var);
                    ContextCompat.startForegroundService(my1Var.f9928, el2.m5157(my1Var.f9928, lt2.m6892(de3Var.f4412), zn0Var));
                }
            }
            xc3 m6892 = lt2.m6892(m7538);
            String str = el2.f5081;
            Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
            intent.setAction("ACTION_NOTIFY");
            intent.putExtra("KEY_NOTIFICATION_ID", zn0Var.f17424);
            intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", zn0Var.f17423);
            intent.putExtra("KEY_NOTIFICATION", zn0Var.f17425);
            intent.putExtra("KEY_WORKSPEC_ID", m6892.f16205);
            intent.putExtra("KEY_GENERATION", m6892.f16204);
            context.startService(intent);
        }
        return null;
    }
}
