package i;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yn0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String f16892 = qb1.m8389("ForceStopRunnable");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final long f16893 = 315360000000L;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f16894;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zc3 f16895;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f16896 = 0;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final v01 f16897;

    public yn0(Context context, zc3 zc3Var) {
        this.f16894 = context.getApplicationContext();
        this.f16895 = zc3Var;
        this.f16897 = zc3Var.f17249;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10158(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
        long currentTimeMillis = System.currentTimeMillis() + f16893;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        zc3 zc3Var = this.f16895;
        try {
            zc3Var.f17251.getClass();
            Context context = this.f16894;
            qb1.m8390().getClass();
            boolean m8586 = qk0.m8586(context);
            String str = f16892;
            if (!m8586) {
                qb1.m8390().m8394(str, "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialize WorkManager from directBootAware components. See https://developer.android.com/training/articles/direct-boot");
                IllegalStateException illegalStateException = new IllegalStateException("WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialize WorkManager from directBootAware components. See https://developer.android.com/training/articles/direct-boot");
                zc3Var.f17251.getClass();
                throw illegalStateException;
            }
            while (true) {
                try {
                    qk0.m8581(context);
                    qb1.m8390().getClass();
                    try {
                        m10159();
                        return;
                    } catch (SQLiteException e) {
                        this.f16896++;
                        if (this.f16896 >= 3) {
                            if (!(e instanceof SQLiteAccessPermException) && !(e instanceof SQLiteCantOpenDatabaseException) && !(e instanceof SQLiteConstraintException) && !(e instanceof SQLiteDatabaseCorruptException) && !(e instanceof SQLiteDatabaseLockedException) && !(e instanceof SQLiteDiskIOException) && !(e instanceof SQLiteFullException) && !(e instanceof SQLiteTableLockedException)) {
                                throw e;
                            }
                            qb1.m8390().m8393(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            IllegalStateException illegalStateException2 = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            zc3Var.f17251.getClass();
                            throw illegalStateException2;
                        }
                        qb1.m8390().getClass();
                        try {
                            Thread.sleep(this.f16896 * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    qb1.m8390().m8394(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException3 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    zc3Var.f17251.getClass();
                    throw illegalStateException3;
                }
            }
        } finally {
            zc3Var.m10351();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10159() {
        boolean z;
        a72 a72Var;
        z20 z20Var;
        int i2;
        PendingIntent broadcast;
        v01 v01Var = this.f16897;
        zc3 zc3Var = this.f16895;
        WorkDatabase workDatabase = zc3Var.f17253;
        gu guVar = zc3Var.f17251;
        v01 v01Var2 = zc3Var.f17249;
        String str = jl2.f7872;
        Context context = this.f16894;
        JobScheduler m5078 = e51.m5078(context);
        ArrayList m6328 = jl2.m6328(context, m5078);
        List list = (List) lt2.m6906(workDatabase.mo2606().f6724, true, false, new lx(8));
        HashSet hashSet = new HashSet(m6328 != null ? m6328.size() : 0);
        if (m6328 != null && !m6328.isEmpty()) {
            Iterator it = m6328.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                xc3 m6327 = jl2.m6327(jobInfo);
                if (m6327 != null) {
                    hashSet.add(m6327.f16205);
                } else {
                    jl2.m6329(m5078, jobInfo.getId());
                }
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (!hashSet.contains((String) it2.next())) {
                    qb1.m8390().getClass();
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            workDatabase.m3368();
            try {
                nd3 mo2603 = workDatabase.mo2603();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    mo2603.m7530(-1L, (String) it3.next());
                }
                workDatabase.m3363();
                workDatabase.m3362();
            } finally {
                workDatabase.m3362();
            }
        }
        nd3 mo26032 = workDatabase.mo2603();
        ed3 mo2605 = workDatabase.mo2605();
        workDatabase.m3368();
        List<jd3> list2 = (List) lt2.m6906(mo26032.f10214, true, false, new lx(20));
        boolean z2 = (list2 == null || list2.isEmpty()) ? false : true;
        if (z2) {
            for (jd3 jd3Var : list2) {
                yc3 yc3Var = yc3.f16702;
                String str2 = jd3Var.f7716;
                mo26032.m7535(yc3Var, str2);
                mo26032.m7533(-512, str2);
                mo26032.m7530(-1L, str2);
            }
        }
        lt2.m6906(mo2605.f4997, false, true, new lx(13));
        workDatabase.m3363();
        boolean z3 = z2 || z;
        Long m5704 = v01Var2.f14941.mo2602().m5704("reschedule_needed");
        int i3 = 4;
        if (m5704 == null || m5704.longValue() != 1) {
            try {
                i2 = Build.VERSION.SDK_INT;
                int i4 = i2 >= 31 ? 570425344 : 536870912;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                broadcast = PendingIntent.getBroadcast(context, -1, intent, i4);
            } catch (IllegalArgumentException | SecurityException unused) {
                qb1.m8390().getClass();
            }
            if (i2 >= 30) {
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long m57042 = v01Var.f14941.mo2602().m5704("last_force_stop_ms");
                    long longValue = m57042 != null ? m57042.longValue() : 0L;
                    for (int i5 = 0; i5 < historicalProcessExitReasons.size(); i5++) {
                        ApplicationExitInfo m9711 = vk0.m9711(historicalProcessExitReasons.get(i5));
                        if (m9711.getReason() == 10 && m9711.getTimestamp() >= longValue) {
                            qb1.m8390().getClass();
                            zc3Var.m10349();
                            guVar.f6312.getClass();
                            long currentTimeMillis = System.currentTimeMillis();
                            v01Var.getClass();
                            fx1 fx1Var = new fx1("last_force_stop_ms", Long.valueOf(currentTimeMillis));
                            gx1 mo2602 = v01Var.f14941.mo2602();
                            a72Var = mo2602.f6380;
                            z20Var = new z20(i3, mo2602, fx1Var);
                        }
                    }
                }
            } else if (broadcast == null) {
                m10158(context);
                qb1.m8390().getClass();
                zc3Var.m10349();
                guVar.f6312.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                v01Var.getClass();
                fx1 fx1Var2 = new fx1("last_force_stop_ms", Long.valueOf(currentTimeMillis2));
                gx1 mo26022 = v01Var.f14941.mo2602();
                a72Var = mo26022.f6380;
                z20Var = new z20(i3, mo26022, fx1Var2);
            }
            if (z3) {
                qb1.m8390().getClass();
                wb2.m9790(guVar, workDatabase, zc3Var.f17244);
                return;
            }
            return;
        }
        qb1.m8390().getClass();
        zc3Var.m10349();
        fx1 fx1Var3 = new fx1("reschedule_needed", 0L);
        gx1 mo26023 = v01Var2.f14941.mo2602();
        a72Var = mo26023.f6380;
        z20Var = new z20(i3, mo26023, fx1Var3);
        lt2.m6906(a72Var, false, true, z20Var);
    }
}
