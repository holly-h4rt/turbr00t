package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class s implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13254;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13255;

    public /* synthetic */ s(co1 co1Var, bo1 bo1Var) {
        this.f13254 = 3;
        this.f13255 = co1Var;
    }

    public /* synthetic */ s(nd3 nd3Var, jd3 jd3Var) {
        this.f13254 = 6;
        this.f13255 = jd3Var;
    }

    public /* synthetic */ s(Object obj, int i2) {
        this.f13254 = i2;
        this.f13255 = obj;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2 = this.f13254;
        zw2 zw2Var = zw2.f17509;
        Object obj2 = this.f13255;
        if (i2 == 0) {
            return obj == ((t) obj2) ? "(this Collection)" : String.valueOf(obj);
        }
        if (i2 == 1) {
            ((IOException) obj).getClass();
            String str = ve3.f15212;
            ((n70) obj2).f10036 = true;
            return zw2Var;
        }
        if (i2 == 2) {
            return ((nh1) obj2).m7544(((Integer) obj).intValue());
        }
        if (i2 == 3) {
            ((co1) obj2).mo4021(null);
            return zw2Var;
        }
        if (i2 == 4) {
            bq0 bq0Var = (bq0) obj;
            bq0Var.getClass();
            ((x62) obj2).f16112 = bq0Var;
            return zw2Var;
        }
        if (i2 == 5) {
            obj.getClass();
            return ((lq0) obj2).invoke();
        }
        jd3 jd3Var = (jd3) obj2;
        n72 n72Var = (n72) obj;
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558("UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?");
        try {
            fc2.m5350(mo6558, jd3Var);
            mo6558.mo6376();
            y21.m9972(mo6558, null);
            bd3.m3757(n72Var);
            return zw2Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                y21.m9972(mo6558, th);
                throw th2;
            }
        }
    }
}
