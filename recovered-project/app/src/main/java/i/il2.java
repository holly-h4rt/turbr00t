package i;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class il2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final fc2 f7328;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ComponentName f7329;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f7330;

    static {
        qb1.m8389("SystemJobInfoConverter");
    }

    public il2(Context context, fc2 fc2Var, boolean z) {
        this.f7328 = fc2Var;
        this.f7329 = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f7330 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0085  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JobInfo m6131(jd3 jd3Var, int i2) {
        int i3;
        long max;
        int i4;
        String str;
        gw gwVar = jd3Var.f7712;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", jd3Var.f7716);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", jd3Var.f7722);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", jd3Var.m6243());
        JobInfo.Builder builder = new JobInfo.Builder(i2, this.f7329);
        boolean z = gwVar.f6360;
        Set<fw> set = gwVar.f6355;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = gwVar.f6354;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        NetworkRequest m5703 = gwVar.m5703();
        int i5 = Build.VERSION.SDK_INT;
        if (m5703 != null) {
            extras.getClass();
        } else {
            op1 op1Var = gwVar.f6359;
            if (i5 < 30 || op1Var != op1.f10836) {
                int ordinal = op1Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        i3 = 2;
                        if (ordinal != 2) {
                            i3 = 3;
                            if (ordinal != 3) {
                                i3 = 4;
                                if (ordinal != 4) {
                                    qb1 m8390 = qb1.m8390();
                                    op1Var.toString();
                                    m8390.getClass();
                                }
                            }
                        }
                    }
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                extras.setRequiredNetworkType(i3);
                if (!z2) {
                    extras.setBackoffCriteria(jd3Var.f7702, jd3Var.f7705 == gc.f6091 ? 0 : 1);
                }
                long m6242 = jd3Var.m6242();
                this.f7328.getClass();
                max = Math.max(m6242 - System.currentTimeMillis(), 0L);
                if (max <= 0) {
                    extras.setMinimumLatency(max);
                } else if (!jd3Var.f7699 && this.f7330) {
                    extras.setImportantWhileForeground(true);
                }
                if (!set.isEmpty()) {
                    for (fw fwVar : set) {
                        extras.addTriggerContentUri(new JobInfo.TriggerContentUri(fwVar.f5785, fwVar.f5784 ? 1 : 0));
                    }
                    extras.setTriggerContentUpdateDelay(gwVar.f6356);
                    extras.setTriggerContentMaxDelay(gwVar.f6357);
                }
                extras.setPersisted(false);
                i4 = Build.VERSION.SDK_INT;
                extras.setRequiresBatteryNotLow(gwVar.f6352);
                extras.setRequiresStorageNotLow(gwVar.f6353);
                Object[] objArr = jd3Var.f7704 <= 0;
                boolean z3 = max > 0;
                if (i4 >= 31 && jd3Var.f7699 && objArr == false && !z3) {
                    extras.setExpedited(true);
                }
                if (i4 >= 35 && (str = jd3Var.f7719) != null) {
                    extras.setTraceTag(str);
                }
                return extras.build();
            }
            m5703 = new NetworkRequest.Builder().addCapability(25).build();
        }
        extras.setRequiredNetwork(m5703);
        if (!z2) {
        }
        long m62422 = jd3Var.m6242();
        this.f7328.getClass();
        max = Math.max(m62422 - System.currentTimeMillis(), 0L);
        if (max <= 0) {
        }
        if (!set.isEmpty()) {
        }
        extras.setPersisted(false);
        i4 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(gwVar.f6352);
        extras.setRequiresStorageNotLow(gwVar.f6353);
        if (jd3Var.f7704 <= 0) {
        }
        if (max > 0) {
        }
        if (i4 >= 31) {
            extras.setExpedited(true);
        }
        if (i4 >= 35) {
            extras.setTraceTag(str);
        }
        return extras.build();
    }
}
