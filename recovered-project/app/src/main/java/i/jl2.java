package i;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jl2 implements tb2 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final String f7872 = qb1.m8389("SystemJobScheduler");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final gu f7873;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f7874;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final JobScheduler f7875;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final WorkDatabase f7876;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final il2 f7877;

    public jl2(Context context, WorkDatabase workDatabase, gu guVar) {
        JobScheduler m5078 = e51.m5078(context);
        il2 il2Var = new il2(context, guVar.f6312, guVar.f6309);
        this.f7874 = context;
        this.f7875 = m5078;
        this.f7877 = il2Var;
        this.f7876 = workDatabase;
        this.f7873 = guVar;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static xc3 m6327(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return new xc3(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
                }
            } catch (NullPointerException unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ArrayList m6328(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        String str = e51.f4858;
        jobScheduler.getClass();
        ArrayList arrayList = null;
        try {
            list = jobScheduler.getAllPendingJobs();
            list.getClass();
        } catch (Throwable th) {
            qb1.m8390().m8393(e51.f4858, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list != null) {
            arrayList = new ArrayList(list.size());
            ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
            for (JobInfo jobInfo : list) {
                if (componentName.equals(jobInfo.getService())) {
                    arrayList.add(jobInfo);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m6329(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            qb1.m8390().m8393(f7872, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i2)), th);
        }
    }

    @Override // i.tb2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo6330(jd3... jd3VarArr) {
        int intValue;
        gu guVar = this.f7873;
        WorkDatabase workDatabase = this.f7876;
        int i2 = 0;
        final v01 v01Var = new v01(workDatabase, 0);
        for (jd3 jd3Var : jd3VarArr) {
            workDatabase.m3368();
            try {
                jd3 m7538 = workDatabase.mo2603().m7538(jd3Var.f7716);
                if (m7538 == null || m7538.f7715 != yc3.f16702) {
                    qb1.m8390().getClass();
                } else {
                    xc3 m6892 = lt2.m6892(jd3Var);
                    int i3 = m6892.f16204;
                    String str = m6892.f16205;
                    hl2 mo2606 = workDatabase.mo2606();
                    mo2606.getClass();
                    str.getClass();
                    fl2 fl2Var = (fl2) lt2.m6906(mo2606.f6724, true, false, new gl2(str, i3, i2));
                    if (fl2Var != null) {
                        intValue = fl2Var.f5666;
                    } else {
                        guVar.getClass();
                        final int i4 = guVar.f6313;
                        Object m3360 = v01Var.f14941.m3360(new Callable() { // from class: i.u01
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = v01.this.f14941;
                                Long m5704 = workDatabase2.mo2602().m5704("next_job_scheduler_id");
                                int i5 = 0;
                                int longValue = m5704 != null ? (int) m5704.longValue() : 0;
                                int i6 = longValue == Integer.MAX_VALUE ? 0 : longValue + 1;
                                gx1 mo2602 = workDatabase2.mo2602();
                                lt2.m6906(mo2602.f6380, false, true, new z20(4, mo2602, new fx1("next_job_scheduler_id", Long.valueOf(i6))));
                                if (longValue < 0 || longValue > i4) {
                                    gx1 mo26022 = workDatabase2.mo2602();
                                    lt2.m6906(mo26022.f6380, false, true, new z20(4, mo26022, new fx1("next_job_scheduler_id", 1L)));
                                } else {
                                    i5 = longValue;
                                }
                                return Integer.valueOf(i5);
                            }
                        });
                        m3360.getClass();
                        intValue = ((Number) m3360).intValue();
                    }
                    if (fl2Var == null) {
                        fl2 fl2Var2 = new fl2(str, i3, intValue);
                        hl2 mo26062 = workDatabase.mo2606();
                        mo26062.getClass();
                        lt2.m6906(mo26062.f6724, false, true, new z20(5, mo26062, fl2Var2));
                    }
                    m6331(jd3Var, intValue);
                }
                workDatabase.m3363();
                workDatabase.m3362();
            } catch (Throwable th) {
                workDatabase.m3362();
                throw th;
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m6331(jd3 jd3Var, int i2) {
        String str;
        List<JobInfo> list;
        String str2;
        String str3 = f7872;
        JobInfo m6131 = this.f7877.m6131(jd3Var, i2);
        qb1.m8390().getClass();
        try {
            if (this.f7875.schedule(m6131) == 0) {
                qb1.m8390().getClass();
                if (jd3Var.f7699 && jd3Var.f7700 == xs1.f16376) {
                    jd3Var.f7699 = false;
                    qb1.m8390().getClass();
                    m6331(jd3Var, i2);
                }
            }
        } catch (IllegalStateException e) {
            String str4 = e51.f4858;
            Context context = this.f7874;
            context.getClass();
            WorkDatabase workDatabase = this.f7876;
            workDatabase.getClass();
            gu guVar = this.f7873;
            guVar.getClass();
            int i3 = Build.VERSION.SDK_INT;
            int i4 = i3 >= 31 ? 150 : 100;
            int size = ((List) lt2.m6906(workDatabase.mo2603().f10214, true, false, new lx(16))).size();
            if (i3 >= 34) {
                JobScheduler m5078 = e51.m5078(context);
                String str5 = null;
                try {
                    list = m5078.getAllPendingJobs();
                    list.getClass();
                } catch (Throwable th) {
                    qb1.m8390().m8393(e51.f4858, "getAllPendingJobs() is not reliable on this device.", th);
                    list = null;
                }
                if (list != null) {
                    ArrayList m6328 = m6328(context, m5078);
                    int size2 = m6328 != null ? list.size() - m6328.size() : 0;
                    if (size2 == 0) {
                        str2 = null;
                    } else {
                        str2 = size2 + " of which are not owned by WorkManager";
                    }
                    Object systemService = context.getSystemService("jobscheduler");
                    systemService.getClass();
                    ArrayList m63282 = m6328(context, (JobScheduler) systemService);
                    int size3 = m63282 != null ? m63282.size() : 0;
                    if (size3 != 0) {
                        str5 = size3 + " from WorkManager in the default namespace";
                    }
                    str = lr.m6817(ja.m6227(new String[]{list.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str2, str5}), ",\n", null, null, null, 62);
                }
                str = "<faulty JobScheduler failed to getPendingJobs>";
            } else {
                ArrayList m63283 = m6328(context, e51.m5078(context));
                if (m63283 != null) {
                    str = m63283.size() + " jobs from WorkManager";
                }
                str = "<faulty JobScheduler failed to getPendingJobs>";
            }
            String str6 = "JobScheduler " + i4 + " job limit exceeded.\nIn JobScheduler there are " + str + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + guVar.f6308 + ".";
            qb1.m8390().m8394(str3, str6);
            ab2.m3400(str6, e);
        } catch (Throwable th2) {
            qb1.m8390().m8393(str3, "Unable to schedule " + jd3Var, th2);
        }
    }

    @Override // i.tb2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo6332(String str) {
        ArrayList arrayList;
        Context context = this.f7874;
        JobScheduler jobScheduler = this.f7875;
        ArrayList m6328 = m6328(context, jobScheduler);
        if (m6328 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = m6328.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                xc3 m6327 = m6327(jobInfo);
                if (m6327 != null && str.equals(m6327.f16205)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            qb1.m8390().getClass();
            m6329(jobScheduler, intValue);
        }
        hl2 mo2606 = this.f7876.mo2606();
        mo2606.getClass();
        str.getClass();
        lt2.m6906(mo2606.f6724, false, true, new y20(str, 5));
    }

    @Override // i.tb2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean mo6333() {
        return true;
    }
}
