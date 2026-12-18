package i;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l52 extends yl1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Context f8810;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ int f8811 = 1;

    public l52(Context context) {
        super(9, 10);
        this.f8810 = context;
    }

    public l52(Context context, int i2, int i3) {
        super(i2, i3);
        this.f8810 = context;
    }

    @Override // i.yl1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo6680(bq0 bq0Var) {
        int i2 = this.f8811;
        Context context = this.f8810;
        bq0Var.getClass();
        if (i2 == 0) {
            if (this.f16826 >= 10) {
                bq0Var.m3818(new Object[]{"reschedule_needed", 1});
                return;
            } else {
                context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                return;
            }
        }
        bq0Var.m3813("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            bq0Var.m3817();
            try {
                bq0Var.m3818(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                bq0Var.m3818(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                sharedPreferences.edit().clear().apply();
                bq0Var.m3819();
            } finally {
                bq0Var.m3815();
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
            int i3 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
            int i4 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
            bq0Var.m3817();
            bq0Var.m3818(new Object[]{"next_job_scheduler_id", Integer.valueOf(i3)});
            bq0Var.m3818(new Object[]{"next_alarm_manager_id", Integer.valueOf(i4)});
            sharedPreferences2.edit().clear().apply();
            bq0Var.m3819();
        }
    }
}
