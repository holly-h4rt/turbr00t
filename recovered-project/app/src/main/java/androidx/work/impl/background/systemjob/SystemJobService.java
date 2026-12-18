package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import i.ab2;
import i.f30;
import i.fd1;
import i.i7;
import i.ip1;
import i.jk;
import i.jz;
import i.my1;
import i.qb1;
import i.rh0;
import i.sh2;
import i.xc3;
import i.zc3;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SystemJobService extends JobService implements rh0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String f1726 = qb1.m8389("SystemJobService");

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public zc3 f1727;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public fd1 f1729;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final HashMap f1728 = new HashMap();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final jz f1730 = new jz(2);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static xc3 m2613(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return new xc3(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
            }
        } catch (NullPointerException unused) {
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2614(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            jk.m6318(f30.m5288("Cannot invoke ", str, " on a background thread"));
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            zc3 m10348 = zc3.m10348(getApplicationContext());
            this.f1727 = m10348;
            my1 my1Var = m10348.f17245;
            this.f1729 = new fd1(my1Var, m10348.f17246);
            my1Var.m7339(this);
        } catch (IllegalStateException e) {
            if (Application.class.equals(getApplication().getClass())) {
                qb1.m8390().getClass();
            } else {
                ab2.m3400("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        zc3 zc3Var = this.f1727;
        if (zc3Var != null) {
            my1 my1Var = zc3Var.f17245;
            synchronized (my1Var.f9920) {
                my1Var.f9925.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        m2614("onStartJob");
        if (this.f1727 == null) {
            qb1.m8390().getClass();
            jobFinished(jobParameters, true);
        } else {
            xc3 m2613 = m2613(jobParameters);
            if (m2613 == null) {
                qb1.m8390().m8394(f1726, "WorkSpec id not found!");
            } else {
                HashMap hashMap = this.f1728;
                if (!hashMap.containsKey(m2613)) {
                    qb1 m8390 = qb1.m8390();
                    m2613.toString();
                    m8390.getClass();
                    hashMap.put(m2613, jobParameters);
                    fd1 fd1Var = new fd1(26);
                    if (jobParameters.getTriggeredContentUris() != null) {
                        fd1Var.f5531 = Arrays.asList(jobParameters.getTriggeredContentUris());
                    }
                    if (jobParameters.getTriggeredContentAuthorities() != null) {
                        fd1Var.f5530 = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                    }
                    i7.m6045(jobParameters);
                    this.f1729.m5360(this.f1730.m6378(m2613), fd1Var);
                    return true;
                }
                qb1 m83902 = qb1.m8390();
                m2613.toString();
                m83902.getClass();
            }
        }
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        m2614("onStopJob");
        if (this.f1727 == null) {
            qb1.m8390().getClass();
            return true;
        }
        xc3 m2613 = m2613(jobParameters);
        if (m2613 == null) {
            qb1.m8390().m8394(f1726, "WorkSpec id not found!");
            return false;
        }
        qb1 m8390 = qb1.m8390();
        m2613.toString();
        m8390.getClass();
        this.f1728.remove(m2613);
        sh2 m6382 = this.f1730.m6382(m2613);
        if (m6382 != null) {
            int m6138 = Build.VERSION.SDK_INT >= 31 ? ip1.m6138(jobParameters) : -512;
            fd1 fd1Var = this.f1729;
            fd1Var.getClass();
            fd1Var.m5361(m6382, m6138);
        }
        my1 my1Var = this.f1727.f17245;
        String str = m2613.f16205;
        synchronized (my1Var.f9920) {
            contains = my1Var.f9924.contains(str);
        }
        return true ^ contains;
    }

    @Override // i.rh0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo2615(xc3 xc3Var, boolean z) {
        m2614("onExecuted");
        JobParameters jobParameters = (JobParameters) this.f1728.remove(xc3Var);
        this.f1730.m6382(xc3Var);
        if (jobParameters != null) {
            qb1.m8390().getClass();
            jobFinished(jobParameters, z);
        }
    }
}
