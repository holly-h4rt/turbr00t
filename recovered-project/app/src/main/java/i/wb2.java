package i;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class wb2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f15696 = 0;

    static {
        qb1.m8389("Schedulers");
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9790(gu guVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        nd3 mo2603 = workDatabase.mo2603();
        workDatabase.m3368();
        try {
            a72 a72Var = mo2603.f10214;
            List list2 = (List) lt2.m6906(a72Var, true, false, new lx(15));
            m9791(mo2603, guVar.f6312, list2);
            List list3 = (List) lt2.m6906(a72Var, true, false, new lx(18));
            final int i2 = guVar.f6308;
            List list4 = (List) lt2.m6906(a72Var, true, false, new mq0() { // from class: i.md3
                @Override // i.mq0
                public final Object invoke(Object obj) {
                    int i3;
                    Integer valueOf;
                    int i4 = i2;
                    n72 n72Var = (n72) obj;
                    n72Var.getClass();
                    p72 mo6558 = n72Var.mo6558("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
                    try {
                        mo6558.mo6373(1, i4);
                        int m8511 = qe3.m8511(mo6558, "id");
                        int m85112 = qe3.m8511(mo6558, "state");
                        int m85113 = qe3.m8511(mo6558, "worker_class_name");
                        int m85114 = qe3.m8511(mo6558, "input_merger_class_name");
                        int m85115 = qe3.m8511(mo6558, "input");
                        int m85116 = qe3.m8511(mo6558, "output");
                        int m85117 = qe3.m8511(mo6558, "initial_delay");
                        int m85118 = qe3.m8511(mo6558, "interval_duration");
                        int m85119 = qe3.m8511(mo6558, "flex_duration");
                        int m851110 = qe3.m8511(mo6558, "run_attempt_count");
                        int m851111 = qe3.m8511(mo6558, "backoff_policy");
                        int m851112 = qe3.m8511(mo6558, "backoff_delay_duration");
                        int m851113 = qe3.m8511(mo6558, "last_enqueue_time");
                        int m851114 = qe3.m8511(mo6558, "minimum_retention_duration");
                        int m851115 = qe3.m8511(mo6558, "schedule_requested_at");
                        int m851116 = qe3.m8511(mo6558, "run_in_foreground");
                        int m851117 = qe3.m8511(mo6558, "out_of_quota_policy");
                        int m851118 = qe3.m8511(mo6558, "period_count");
                        int m851119 = qe3.m8511(mo6558, "generation");
                        int m851120 = qe3.m8511(mo6558, "next_schedule_time_override");
                        int m851121 = qe3.m8511(mo6558, "next_schedule_time_override_generation");
                        int m851122 = qe3.m8511(mo6558, "stop_reason");
                        int m851123 = qe3.m8511(mo6558, "trace_tag");
                        int m851124 = qe3.m8511(mo6558, "backoff_on_system_interruptions");
                        int m851125 = qe3.m8511(mo6558, "required_network_type");
                        int m851126 = qe3.m8511(mo6558, "required_network_request");
                        int m851127 = qe3.m8511(mo6558, "requires_charging");
                        int m851128 = qe3.m8511(mo6558, "requires_device_idle");
                        int m851129 = qe3.m8511(mo6558, "requires_battery_not_low");
                        int m851130 = qe3.m8511(mo6558, "requires_storage_not_low");
                        int m851131 = qe3.m8511(mo6558, "trigger_content_update_delay");
                        int m851132 = qe3.m8511(mo6558, "trigger_max_content_delay");
                        int m851133 = qe3.m8511(mo6558, "content_uri_triggers");
                        ArrayList arrayList = new ArrayList();
                        while (mo6558.mo6376()) {
                            String text = mo6558.getText(m8511);
                            int i5 = m851113;
                            int i6 = m851114;
                            yc3 m9575 = uv2.m9575((int) mo6558.getLong(m85112));
                            String text2 = mo6558.getText(m85113);
                            String text3 = mo6558.getText(m85114);
                            byte[] blob = mo6558.getBlob(m85115);
                            kz kzVar = kz.f8713;
                            kz m9551 = uv2.m9551(blob);
                            kz m95512 = uv2.m9551(mo6558.getBlob(m85116));
                            long j = mo6558.getLong(m85117);
                            long j2 = mo6558.getLong(m85118);
                            long j3 = mo6558.getLong(m85119);
                            int i7 = (int) mo6558.getLong(m851110);
                            int i8 = m8511;
                            int i9 = m85112;
                            gc O = uv2.O((int) mo6558.getLong(m851111));
                            long j4 = mo6558.getLong(m851112);
                            long j5 = mo6558.getLong(i5);
                            long j6 = mo6558.getLong(i6);
                            int i10 = m851115;
                            long j7 = mo6558.getLong(i10);
                            m851115 = i10;
                            int i11 = m851116;
                            int i12 = m85113;
                            boolean z = ((int) mo6558.getLong(i11)) != 0;
                            int i13 = m851117;
                            int i14 = m85114;
                            xs1 m9574 = uv2.m9574((int) mo6558.getLong(i13));
                            int i15 = m851118;
                            int i16 = (int) mo6558.getLong(i15);
                            int i17 = m851119;
                            int i18 = (int) mo6558.getLong(i17);
                            int i19 = m851120;
                            long j8 = mo6558.getLong(i19);
                            int i20 = m851121;
                            int i21 = (int) mo6558.getLong(i20);
                            m851121 = i20;
                            int i22 = m851122;
                            int i23 = (int) mo6558.getLong(i22);
                            int i24 = m851123;
                            Boolean bool = null;
                            String text4 = mo6558.isNull(i24) ? null : mo6558.getText(i24);
                            int i25 = m851124;
                            if (mo6558.isNull(i25)) {
                                i3 = i24;
                                m851122 = i22;
                                valueOf = null;
                            } else {
                                i3 = i24;
                                m851122 = i22;
                                valueOf = Integer.valueOf((int) mo6558.getLong(i25));
                            }
                            if (valueOf != null) {
                                bool = Boolean.valueOf(valueOf.intValue() != 0);
                            }
                            Boolean bool2 = bool;
                            int i26 = m851125;
                            op1 m9582 = uv2.m9582((int) mo6558.getLong(i26));
                            int i27 = m851126;
                            jp1 m9587 = uv2.m9587(mo6558.getBlob(i27));
                            int i28 = m851127;
                            boolean z2 = ((int) mo6558.getLong(i28)) != 0;
                            int i29 = m851128;
                            boolean z3 = ((int) mo6558.getLong(i29)) != 0;
                            int i30 = m851129;
                            boolean z4 = ((int) mo6558.getLong(i30)) != 0;
                            m851129 = i30;
                            int i31 = m851130;
                            int i32 = m851131;
                            int i33 = m851132;
                            m851131 = i32;
                            int i34 = m851133;
                            arrayList.add(new jd3(text, m9575, text2, text3, m9551, m95512, j, j2, j3, new gw(m9587, m9582, z2, z3, z4, ((int) mo6558.getLong(i31)) != 0, mo6558.getLong(i32), mo6558.getLong(i33), uv2.m9565(mo6558.getBlob(i34))), i7, O, j4, j5, j6, j7, z, m9574, i16, i18, j8, i21, i23, text4, bool2));
                            m851128 = i29;
                            m85114 = i14;
                            m851117 = i13;
                            m851118 = i15;
                            m851119 = i17;
                            m851120 = i19;
                            m851123 = i3;
                            m851124 = i25;
                            m851125 = i26;
                            m851126 = i27;
                            m851127 = i28;
                            m851133 = i34;
                            m851132 = i33;
                            m851130 = i31;
                            m8511 = i8;
                            m85113 = i12;
                            m851113 = i5;
                            m851114 = i6;
                            m85112 = i9;
                            m851116 = i11;
                        }
                        return arrayList;
                    } finally {
                        mo6558.close();
                    }
                }
            });
            m9791(mo2603, guVar.f6312, list4);
            list4.addAll(list2);
            workDatabase.m3363();
            workDatabase.m3362();
            m9792(list4, list, true);
            m9792(list3, list, false);
        } catch (Throwable th) {
            workDatabase.m3362();
            throw th;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9791(nd3 nd3Var, fc2 fc2Var, List list) {
        if (list.size() > 0) {
            fc2Var.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                nd3Var.m7530(currentTimeMillis, ((jd3) it.next()).f7716);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m9792(List list, List list2, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        jd3[] jd3VarArr = (jd3[]) list.toArray(new jd3[list.size()]);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            tb2 tb2Var = (tb2) it.next();
            if (tb2Var.mo6333() == z) {
                tb2Var.mo6330(jd3VarArr);
            }
        }
    }
}
