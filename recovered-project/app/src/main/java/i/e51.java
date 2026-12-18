package i;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e51 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f4858 = qb1.m8389("SystemJobScheduler");

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final JobScheduler m5078(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("jobscheduler");
        systemService.getClass();
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? d1.m4168(jobScheduler) : jobScheduler;
    }
}
