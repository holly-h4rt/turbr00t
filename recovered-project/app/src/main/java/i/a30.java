package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a30 extends qk0 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final /* synthetic */ int f2499;

    public /* synthetic */ a30(int i2) {
        this.f2499 = i2;
    }

    @Override // i.qk0
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String mo3323() {
        int i2 = this.f2499;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)" : "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)" : "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)" : "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)" : "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)" : "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ba, code lost:
    
        if (r6 != 1) goto L19;
     */
    @Override // i.qk0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3324(p72 p72Var, Object obj) {
        String str;
        int i2;
        int i3 = this.f2499;
        int i4 = 1;
        if (i3 == 0) {
            w20 w20Var = (w20) obj;
            p72Var.getClass();
            w20Var.getClass();
            p72Var.mo6375(1, w20Var.f15529);
            str = w20Var.f15528;
        } else {
            if (i3 == 1) {
                fx1 fx1Var = (fx1) obj;
                p72Var.getClass();
                fx1Var.getClass();
                p72Var.mo6375(1, fx1Var.f5799);
                p72Var.mo6373(2, fx1Var.f5798.longValue());
                return;
            }
            if (i3 == 2) {
                fl2 fl2Var = (fl2) obj;
                p72Var.getClass();
                fl2Var.getClass();
                p72Var.mo6375(1, fl2Var.f5665);
                p72Var.mo6373(2, fl2Var.f5664);
                p72Var.mo6373(3, fl2Var.f5666);
                return;
            }
            if (i3 == 3) {
                cd3 cd3Var = (cd3) obj;
                p72Var.getClass();
                cd3Var.getClass();
                p72Var.mo6375(1, cd3Var.f3679);
                str = cd3Var.f3678;
            } else {
                if (i3 == 4) {
                    jd3 jd3Var = (jd3) obj;
                    p72Var.getClass();
                    jd3Var.getClass();
                    p72Var.mo6375(1, jd3Var.f7716);
                    p72Var.mo6373(2, uv2.m9591(jd3Var.f7715));
                    p72Var.mo6375(3, jd3Var.f7717);
                    p72Var.mo6375(4, jd3Var.f7710);
                    kz kzVar = kz.f8713;
                    p72Var.mo6372(5, uv2.m9592(jd3Var.f7708));
                    p72Var.mo6372(6, uv2.m9592(jd3Var.f7709));
                    p72Var.mo6373(7, jd3Var.f7713);
                    p72Var.mo6373(8, jd3Var.f7714);
                    p72Var.mo6373(9, jd3Var.f7711);
                    p72Var.mo6373(10, jd3Var.f7704);
                    gc gcVar = jd3Var.f7705;
                    gcVar.getClass();
                    int ordinal = gcVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            i2 = 1;
                        }
                        jw0.m6365();
                        return;
                    }
                    i2 = 0;
                    p72Var.mo6373(11, i2);
                    p72Var.mo6373(12, jd3Var.f7702);
                    p72Var.mo6373(13, jd3Var.f7703);
                    p72Var.mo6373(14, jd3Var.f7707);
                    p72Var.mo6373(15, jd3Var.f7706);
                    p72Var.mo6373(16, jd3Var.f7699 ? 1L : 0L);
                    xs1 xs1Var = jd3Var.f7700;
                    xs1Var.getClass();
                    int ordinal2 = xs1Var.ordinal();
                    if (ordinal2 == 0) {
                        i4 = 0;
                    }
                    p72Var.mo6373(17, i4);
                    p72Var.mo6373(18, jd3Var.f7701);
                    p72Var.mo6373(19, jd3Var.f7722);
                    p72Var.mo6373(20, jd3Var.f7723);
                    p72Var.mo6373(21, jd3Var.f7720);
                    p72Var.mo6373(22, jd3Var.f7718);
                    String str2 = jd3Var.f7719;
                    if (str2 == null) {
                        p72Var.mo6374(23);
                    } else {
                        p72Var.mo6375(23, str2);
                    }
                    Boolean bool = jd3Var.f7721;
                    if ((bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null) == null) {
                        p72Var.mo6374(24);
                    } else {
                        p72Var.mo6373(24, r6.intValue());
                    }
                    gw gwVar = jd3Var.f7712;
                    p72Var.mo6373(25, uv2.m9576(gwVar.f6359));
                    p72Var.mo6372(26, uv2.m9584(gwVar.f6358));
                    p72Var.mo6373(27, gwVar.f6360 ? 1L : 0L);
                    p72Var.mo6373(28, gwVar.f6354 ? 1L : 0L);
                    p72Var.mo6373(29, gwVar.f6352 ? 1L : 0L);
                    p72Var.mo6373(30, gwVar.f6353 ? 1L : 0L);
                    p72Var.mo6373(31, gwVar.f6356);
                    p72Var.mo6373(32, gwVar.f6357);
                    p72Var.mo6372(33, uv2.m9595(gwVar.f6355));
                    return;
                }
                od3 od3Var = (od3) obj;
                p72Var.getClass();
                od3Var.getClass();
                p72Var.mo6375(1, od3Var.f10682);
                str = od3Var.f10681;
            }
        }
        p72Var.mo6375(2, str);
    }
}
