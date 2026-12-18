package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import i.a72;
import i.dd3;
import i.hl2;
import i.l30;
import i.lt2;
import i.lx;
import i.mq0;
import i.nd3;
import i.pd3;
import i.qa1;
import i.qb1;
import i.ra1;
import i.zc3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    /* renamed from: ۦۖۢ */
    public final ra1 mo2600() {
        zc3 m10348 = zc3.m10348(this.f13414);
        WorkDatabase workDatabase = m10348.f17253;
        workDatabase.getClass();
        nd3 mo2603 = workDatabase.mo2603();
        dd3 mo2607 = workDatabase.mo2607();
        pd3 mo2604 = workDatabase.mo2604();
        hl2 mo2606 = workDatabase.mo2606();
        m10348.f17251.f6312.getClass();
        final long currentTimeMillis = System.currentTimeMillis() - 86400000;
        List list = (List) lt2.m6906(mo2603.f10214, true, false, new mq0() { // from class: i.ld3
            @Override // i.mq0
            public final Object invoke(Object obj) {
                int i2;
                int i3;
                Integer valueOf;
                long j = currentTimeMillis;
                n72 n72Var = (n72) obj;
                n72Var.getClass();
                p72 mo6558 = n72Var.mo6558("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    mo6558.mo6373(1, j);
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
                        int i4 = m851113;
                        int i5 = m851114;
                        yc3 m9575 = uv2.m9575((int) mo6558.getLong(m85112));
                        String text2 = mo6558.getText(m85113);
                        String text3 = mo6558.getText(m85114);
                        byte[] blob = mo6558.getBlob(m85115);
                        kz kzVar = kz.f8713;
                        kz m9551 = uv2.m9551(blob);
                        kz m95512 = uv2.m9551(mo6558.getBlob(m85116));
                        long j2 = mo6558.getLong(m85117);
                        long j3 = mo6558.getLong(m85118);
                        long j4 = mo6558.getLong(m85119);
                        int i6 = (int) mo6558.getLong(m851110);
                        int i7 = m8511;
                        int i8 = m85112;
                        gc O = uv2.O((int) mo6558.getLong(m851111));
                        long j5 = mo6558.getLong(m851112);
                        long j6 = mo6558.getLong(i4);
                        long j7 = mo6558.getLong(i5);
                        int i9 = m851115;
                        long j8 = mo6558.getLong(i9);
                        m851115 = i9;
                        int i10 = m85114;
                        int i11 = m851116;
                        int i12 = m85113;
                        boolean z = ((int) mo6558.getLong(i11)) != 0;
                        int i13 = m851117;
                        int i14 = m85115;
                        xs1 m9574 = uv2.m9574((int) mo6558.getLong(i13));
                        int i15 = m851118;
                        int i16 = (int) mo6558.getLong(i15);
                        int i17 = m851119;
                        int i18 = (int) mo6558.getLong(i17);
                        long j9 = mo6558.getLong(m851120);
                        int i19 = m851121;
                        int i20 = (int) mo6558.getLong(i19);
                        int i21 = m851122;
                        int i22 = (int) mo6558.getLong(i21);
                        int i23 = m851123;
                        Boolean bool = null;
                        String text4 = mo6558.isNull(i23) ? null : mo6558.getText(i23);
                        int i24 = m851124;
                        if (mo6558.isNull(i24)) {
                            i2 = i20;
                            i3 = i21;
                            valueOf = null;
                        } else {
                            i2 = i20;
                            i3 = i21;
                            valueOf = Integer.valueOf((int) mo6558.getLong(i24));
                        }
                        if (valueOf != null) {
                            bool = Boolean.valueOf(valueOf.intValue() != 0);
                        }
                        m851124 = i24;
                        int i25 = m851125;
                        Boolean bool2 = bool;
                        op1 m9582 = uv2.m9582((int) mo6558.getLong(i25));
                        int i26 = m851126;
                        jp1 m9587 = uv2.m9587(mo6558.getBlob(i26));
                        m851125 = i25;
                        int i27 = m851127;
                        boolean z2 = ((int) mo6558.getLong(i27)) != 0;
                        m851127 = i27;
                        int i28 = m851128;
                        boolean z3 = ((int) mo6558.getLong(i28)) != 0;
                        m851128 = i28;
                        int i29 = m851129;
                        boolean z4 = ((int) mo6558.getLong(i29)) != 0;
                        m851129 = i29;
                        int i30 = m851130;
                        int i31 = m851131;
                        int i32 = m851132;
                        m851131 = i31;
                        int i33 = m851133;
                        arrayList.add(new jd3(text, m9575, text2, text3, m9551, m95512, j2, j3, j4, new gw(m9587, m9582, z2, z3, z4, ((int) mo6558.getLong(i30)) != 0, mo6558.getLong(i31), mo6558.getLong(i32), uv2.m9565(mo6558.getBlob(i33))), i6, O, j5, j6, j7, j8, z, m9574, i16, i18, j9, i2, i22, text4, bool2));
                        m851133 = i33;
                        m851132 = i32;
                        m851130 = i30;
                        m8511 = i7;
                        m85113 = i12;
                        m851116 = i11;
                        m851113 = i4;
                        m85112 = i8;
                        m851118 = i15;
                        m851114 = i5;
                        m85115 = i14;
                        m851117 = i13;
                        m851119 = i17;
                        m851121 = i19;
                        m851122 = i3;
                        m851123 = i23;
                        m851126 = i26;
                        m85114 = i10;
                    }
                    return arrayList;
                } finally {
                    mo6558.close();
                }
            }
        });
        a72 a72Var = mo2603.f10214;
        List list2 = (List) lt2.m6906(a72Var, true, false, new lx(20));
        List list3 = (List) lt2.m6906(a72Var, true, false, new lx(18));
        if (!list.isEmpty()) {
            qb1 m8390 = qb1.m8390();
            int i2 = l30.f8785;
            m8390.getClass();
            qb1 m83902 = qb1.m8390();
            l30.m6667(mo2607, mo2604, mo2606, list);
            m83902.getClass();
        }
        if (!list2.isEmpty()) {
            qb1 m83903 = qb1.m8390();
            int i3 = l30.f8785;
            m83903.getClass();
            qb1 m83904 = qb1.m8390();
            l30.m6667(mo2607, mo2604, mo2606, list2);
            m83904.getClass();
        }
        if (!list3.isEmpty()) {
            qb1 m83905 = qb1.m8390();
            int i4 = l30.f8785;
            m83905.getClass();
            qb1 m83906 = qb1.m8390();
            l30.m6667(mo2607, mo2604, mo2606, list3);
            m83906.getClass();
        }
        return new qa1();
    }
}
