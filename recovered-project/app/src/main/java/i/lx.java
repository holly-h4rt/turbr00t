package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class lx implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9178;

    public /* synthetic */ lx(int i2) {
        this.f9178 = i2;
    }

    public /* synthetic */ lx(Object obj, int i2) {
        this.f9178 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final Object m6925(Object obj) {
        int i2;
        Integer valueOf;
        n72 n72Var = (n72) obj;
        n72Var.getClass();
        p72 mo6558 = n72Var.mo6558("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        try {
            mo6558.mo6373(1, 200L);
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
                int i3 = m851113;
                int i4 = m851114;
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
                int i5 = (int) mo6558.getLong(m851110);
                int i6 = m8511;
                int i7 = m85112;
                gc O = uv2.O((int) mo6558.getLong(m851111));
                long j4 = mo6558.getLong(m851112);
                long j5 = mo6558.getLong(i3);
                long j6 = mo6558.getLong(i4);
                int i8 = m851115;
                long j7 = mo6558.getLong(i8);
                m851115 = i8;
                int i9 = m851116;
                int i10 = m85113;
                boolean z = ((int) mo6558.getLong(i9)) != 0;
                int i11 = m851117;
                int i12 = m85114;
                xs1 m9574 = uv2.m9574((int) mo6558.getLong(i11));
                int i13 = m851118;
                int i14 = (int) mo6558.getLong(i13);
                int i15 = m851119;
                int i16 = (int) mo6558.getLong(i15);
                int i17 = m851120;
                long j8 = mo6558.getLong(i17);
                int i18 = m851121;
                int i19 = (int) mo6558.getLong(i18);
                m851121 = i18;
                int i20 = m851122;
                int i21 = (int) mo6558.getLong(i20);
                int i22 = m851123;
                Boolean bool = null;
                String text4 = mo6558.isNull(i22) ? null : mo6558.getText(i22);
                int i23 = m851124;
                if (mo6558.isNull(i23)) {
                    i2 = i22;
                    m851122 = i20;
                    valueOf = null;
                } else {
                    i2 = i22;
                    m851122 = i20;
                    valueOf = Integer.valueOf((int) mo6558.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                Boolean bool2 = bool;
                int i24 = m851125;
                op1 m9582 = uv2.m9582((int) mo6558.getLong(i24));
                int i25 = m851126;
                jp1 m9587 = uv2.m9587(mo6558.getBlob(i25));
                int i26 = m851127;
                boolean z2 = ((int) mo6558.getLong(i26)) != 0;
                int i27 = m851128;
                boolean z3 = ((int) mo6558.getLong(i27)) != 0;
                int i28 = m851129;
                boolean z4 = ((int) mo6558.getLong(i28)) != 0;
                m851129 = i28;
                int i29 = m851130;
                int i30 = m851131;
                int i31 = m851132;
                m851131 = i30;
                int i32 = m851133;
                arrayList.add(new jd3(text, m9575, text2, text3, m9551, m95512, j, j2, j3, new gw(m9587, m9582, z2, z3, z4, ((int) mo6558.getLong(i29)) != 0, mo6558.getLong(i30), mo6558.getLong(i31), uv2.m9565(mo6558.getBlob(i32))), i5, O, j4, j5, j6, j7, z, m9574, i14, i16, j8, i19, i21, text4, bool2));
                m851128 = i27;
                m85114 = i12;
                m851117 = i11;
                m851118 = i13;
                m851119 = i15;
                m851120 = i17;
                m851123 = i2;
                m851124 = i23;
                m851125 = i24;
                m851126 = i25;
                m851127 = i26;
                m851133 = i32;
                m851132 = i31;
                m851130 = i29;
                m8511 = i6;
                m85113 = i10;
                m851113 = i3;
                m851114 = i4;
                m85112 = i7;
                m851116 = i9;
            }
            return arrayList;
        } finally {
            mo6558.close();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x006c. Please report as an issue. */
    @Override // i.mq0
    public final Object invoke(Object obj) {
        boolean z;
        p72 mo6558;
        String str;
        p72 mo65582;
        int i2;
        p72 mo65583;
        ArrayList arrayList;
        int i3;
        Integer valueOf;
        Boolean bool;
        int i4;
        Integer valueOf2;
        Boolean bool2;
        int i5;
        Integer valueOf3;
        Boolean bool3;
        try {
            try {
                switch (this.f9178) {
                    case 0:
                        ix ixVar = (ix) obj;
                        if (ixVar instanceof nx) {
                            return (nx) ixVar;
                        }
                        return null;
                    case 1:
                        Map.Entry entry = (Map.Entry) obj;
                        entry.getClass();
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Object[]) {
                            value = Arrays.toString((Object[]) value);
                            value.getClass();
                        }
                        return str2 + " : " + value;
                    case 2:
                        w91 w91Var = (w91) obj;
                        w91Var.getClass();
                        y21 y21Var = w91Var.f15641;
                        if (y21Var instanceof w91) {
                            return (w91) y21Var;
                        }
                        return null;
                    case 3:
                        w91 w91Var2 = (w91) obj;
                        w91Var2.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(w91Var2.f15639);
                        sb.append('=');
                        sb.append(w91Var2.f15640);
                        return sb.toString();
                    case 4:
                        ((x00) obj).getClass();
                        throw new dq1(0);
                    case 5:
                        cd2 cd2Var = (cd2) obj;
                        cd2Var.getClass();
                        return cd2Var.iterator();
                    case 6:
                        return obj;
                    case 7:
                        z = true;
                        if (obj != null) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    case 8:
                        n72 n72Var = (n72) obj;
                        n72Var.getClass();
                        mo6558 = n72Var.mo6558("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                        ArrayList arrayList2 = new ArrayList();
                        while (mo6558.mo6376()) {
                            arrayList2.add(mo6558.getText(0));
                        }
                        return arrayList2;
                    case 9:
                        p72 p72Var = (p72) obj;
                        p72Var.getClass();
                        z = p72Var.mo6376();
                        return Boolean.valueOf(z);
                    case 10:
                        p72 p72Var2 = (p72) obj;
                        p72Var2.getClass();
                        td2 td2Var = new td2();
                        while (p72Var2.mo6376()) {
                            td2Var.add(Integer.valueOf((int) p72Var2.getLong(0)));
                        }
                        return bd3.m3744(td2Var);
                    case 11:
                        KTypeProjection kTypeProjection = (KTypeProjection) obj;
                        kTypeProjection.getClass();
                        if (kTypeProjection.getVariance() == null) {
                            return "*";
                        }
                        KType type = kTypeProjection.getType();
                        xv2 xv2Var = type instanceof xv2 ? (xv2) type : null;
                        String m9948 = xv2Var != null ? xv2Var.m9948(true) : String.valueOf(kTypeProjection.getType());
                        int i6 = wv2.f15918[kTypeProjection.getVariance().ordinal()];
                        if (i6 == 1) {
                            return m9948;
                        }
                        if (i6 == 2) {
                            str = "in ";
                        } else {
                            if (i6 != 3) {
                                jw0.m6365();
                                return null;
                            }
                            str = "out ";
                        }
                        return str.concat(m9948);
                    case 12:
                        fv fvVar = (fv) obj;
                        fvVar.getClass();
                        return fvVar.getClass().getSimpleName();
                    case 13:
                        n72 n72Var2 = (n72) obj;
                        n72Var2.getClass();
                        mo6558 = n72Var2.mo6558("DELETE FROM WorkProgress");
                        try {
                            mo6558.mo6376();
                            mo6558.close();
                            return zw2.f17509;
                        } finally {
                        }
                    case 14:
                        n72 n72Var3 = (n72) obj;
                        n72Var3.getClass();
                        mo65582 = n72Var3.mo6558("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                        i2 = mo65582.mo6376() ? (int) mo65582.getLong(0) : 0;
                        mo65582.close();
                        return Integer.valueOf(i2);
                    case 15:
                        n72 n72Var4 = (n72) obj;
                        n72Var4.getClass();
                        mo65583 = n72Var4.mo6558("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
                        int m8511 = qe3.m8511(mo65583, "id");
                        int m85112 = qe3.m8511(mo65583, "state");
                        int m85113 = qe3.m8511(mo65583, "worker_class_name");
                        int m85114 = qe3.m8511(mo65583, "input_merger_class_name");
                        int m85115 = qe3.m8511(mo65583, "input");
                        int m85116 = qe3.m8511(mo65583, "output");
                        int m85117 = qe3.m8511(mo65583, "initial_delay");
                        int m85118 = qe3.m8511(mo65583, "interval_duration");
                        int m85119 = qe3.m8511(mo65583, "flex_duration");
                        int m851110 = qe3.m8511(mo65583, "run_attempt_count");
                        int m851111 = qe3.m8511(mo65583, "backoff_policy");
                        int m851112 = qe3.m8511(mo65583, "backoff_delay_duration");
                        int m851113 = qe3.m8511(mo65583, "last_enqueue_time");
                        int m851114 = qe3.m8511(mo65583, "minimum_retention_duration");
                        int m851115 = qe3.m8511(mo65583, "schedule_requested_at");
                        int m851116 = qe3.m8511(mo65583, "run_in_foreground");
                        int m851117 = qe3.m8511(mo65583, "out_of_quota_policy");
                        int m851118 = qe3.m8511(mo65583, "period_count");
                        int m851119 = qe3.m8511(mo65583, "generation");
                        int m851120 = qe3.m8511(mo65583, "next_schedule_time_override");
                        int m851121 = qe3.m8511(mo65583, "next_schedule_time_override_generation");
                        int m851122 = qe3.m8511(mo65583, "stop_reason");
                        int m851123 = qe3.m8511(mo65583, "trace_tag");
                        int m851124 = qe3.m8511(mo65583, "backoff_on_system_interruptions");
                        int m851125 = qe3.m8511(mo65583, "required_network_type");
                        int m851126 = qe3.m8511(mo65583, "required_network_request");
                        int m851127 = qe3.m8511(mo65583, "requires_charging");
                        int m851128 = qe3.m8511(mo65583, "requires_device_idle");
                        int m851129 = qe3.m8511(mo65583, "requires_battery_not_low");
                        int m851130 = qe3.m8511(mo65583, "requires_storage_not_low");
                        int m851131 = qe3.m8511(mo65583, "trigger_content_update_delay");
                        int m851132 = qe3.m8511(mo65583, "trigger_max_content_delay");
                        int m851133 = qe3.m8511(mo65583, "content_uri_triggers");
                        arrayList = new ArrayList();
                        while (mo65583.mo6376()) {
                            String text = mo65583.getText(m8511);
                            int i7 = m851114;
                            int i8 = m851113;
                            yc3 m9575 = uv2.m9575((int) mo65583.getLong(m85112));
                            String text2 = mo65583.getText(m85113);
                            String text3 = mo65583.getText(m85114);
                            byte[] blob = mo65583.getBlob(m85115);
                            kz kzVar = kz.f8713;
                            kz m9551 = uv2.m9551(blob);
                            kz m95512 = uv2.m9551(mo65583.getBlob(m85116));
                            long j = mo65583.getLong(m85117);
                            long j2 = mo65583.getLong(m85118);
                            long j3 = mo65583.getLong(m85119);
                            int i9 = (int) mo65583.getLong(m851110);
                            int i10 = m85113;
                            int i11 = m85112;
                            gc O = uv2.O((int) mo65583.getLong(m851111));
                            long j4 = mo65583.getLong(m851112);
                            long j5 = mo65583.getLong(i8);
                            long j6 = mo65583.getLong(i7);
                            int i12 = m851115;
                            long j7 = mo65583.getLong(i12);
                            m851115 = i12;
                            int i13 = m851116;
                            int i14 = m85115;
                            boolean z2 = ((int) mo65583.getLong(i13)) != 0;
                            int i15 = m851117;
                            int i16 = m85114;
                            xs1 m9574 = uv2.m9574((int) mo65583.getLong(i15));
                            int i17 = m851118;
                            int i18 = (int) mo65583.getLong(i17);
                            int i19 = m851119;
                            int i20 = (int) mo65583.getLong(i19);
                            int i21 = m851120;
                            long j8 = mo65583.getLong(i21);
                            int i22 = m851121;
                            int i23 = (int) mo65583.getLong(i22);
                            int i24 = m851122;
                            int i25 = (int) mo65583.getLong(i24);
                            int i26 = m851123;
                            String text4 = mo65583.isNull(i26) ? null : mo65583.getText(i26);
                            int i27 = m851124;
                            if (mo65583.isNull(i27)) {
                                m851123 = i26;
                                i3 = i24;
                                valueOf = null;
                            } else {
                                m851123 = i26;
                                i3 = i24;
                                valueOf = Integer.valueOf((int) mo65583.getLong(i27));
                            }
                            if (valueOf != null) {
                                bool = Boolean.valueOf(valueOf.intValue() != 0);
                            } else {
                                bool = null;
                            }
                            m851120 = i21;
                            int i28 = m851125;
                            op1 m9582 = uv2.m9582((int) mo65583.getLong(i28));
                            int i29 = m851126;
                            jp1 m9587 = uv2.m9587(mo65583.getBlob(i29));
                            m851125 = i28;
                            int i30 = m851127;
                            boolean z3 = ((int) mo65583.getLong(i30)) != 0;
                            m851126 = i29;
                            int i31 = m851128;
                            boolean z4 = ((int) mo65583.getLong(i31)) != 0;
                            int i32 = m851129;
                            boolean z5 = ((int) mo65583.getLong(i32)) != 0;
                            m851128 = i31;
                            int i33 = m851130;
                            int i34 = m851131;
                            int i35 = m851132;
                            m851131 = i34;
                            int i36 = m851133;
                            arrayList.add(new jd3(text, m9575, text2, text3, m9551, m95512, j, j2, j3, new gw(m9587, m9582, z3, z4, z5, ((int) mo65583.getLong(i33)) != 0, mo65583.getLong(i34), mo65583.getLong(i35), uv2.m9565(mo65583.getBlob(i36))), i9, O, j4, j5, j6, j7, z2, m9574, i18, i20, j8, i23, i25, text4, bool));
                            m851129 = i32;
                            m85114 = i16;
                            m851117 = i15;
                            m851118 = i17;
                            m851119 = i19;
                            m851121 = i22;
                            m851122 = i3;
                            m851124 = i27;
                            m851127 = i30;
                            m851133 = i36;
                            m851132 = i35;
                            m851130 = i33;
                            m85112 = i11;
                            m851113 = i8;
                            m851114 = i7;
                            m85113 = i10;
                            m85115 = i14;
                            m851116 = i13;
                        }
                        mo65583.close();
                        return arrayList;
                    case 16:
                        n72 n72Var5 = (n72) obj;
                        n72Var5.getClass();
                        mo65583 = n72Var5.mo6558("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
                        int m851134 = qe3.m8511(mo65583, "id");
                        int m851135 = qe3.m8511(mo65583, "state");
                        int m851136 = qe3.m8511(mo65583, "worker_class_name");
                        int m851137 = qe3.m8511(mo65583, "input_merger_class_name");
                        int m851138 = qe3.m8511(mo65583, "input");
                        int m851139 = qe3.m8511(mo65583, "output");
                        int m851140 = qe3.m8511(mo65583, "initial_delay");
                        int m851141 = qe3.m8511(mo65583, "interval_duration");
                        int m851142 = qe3.m8511(mo65583, "flex_duration");
                        int m851143 = qe3.m8511(mo65583, "run_attempt_count");
                        int m851144 = qe3.m8511(mo65583, "backoff_policy");
                        int m851145 = qe3.m8511(mo65583, "backoff_delay_duration");
                        int m851146 = qe3.m8511(mo65583, "last_enqueue_time");
                        int m851147 = qe3.m8511(mo65583, "minimum_retention_duration");
                        int m851148 = qe3.m8511(mo65583, "schedule_requested_at");
                        int m851149 = qe3.m8511(mo65583, "run_in_foreground");
                        int m851150 = qe3.m8511(mo65583, "out_of_quota_policy");
                        int m851151 = qe3.m8511(mo65583, "period_count");
                        int m851152 = qe3.m8511(mo65583, "generation");
                        int m851153 = qe3.m8511(mo65583, "next_schedule_time_override");
                        int m851154 = qe3.m8511(mo65583, "next_schedule_time_override_generation");
                        int m851155 = qe3.m8511(mo65583, "stop_reason");
                        int m851156 = qe3.m8511(mo65583, "trace_tag");
                        int m851157 = qe3.m8511(mo65583, "backoff_on_system_interruptions");
                        int m851158 = qe3.m8511(mo65583, "required_network_type");
                        int m851159 = qe3.m8511(mo65583, "required_network_request");
                        int m851160 = qe3.m8511(mo65583, "requires_charging");
                        int m851161 = qe3.m8511(mo65583, "requires_device_idle");
                        int m851162 = qe3.m8511(mo65583, "requires_battery_not_low");
                        int m851163 = qe3.m8511(mo65583, "requires_storage_not_low");
                        int m851164 = qe3.m8511(mo65583, "trigger_content_update_delay");
                        int m851165 = qe3.m8511(mo65583, "trigger_max_content_delay");
                        int m851166 = qe3.m8511(mo65583, "content_uri_triggers");
                        arrayList = new ArrayList();
                        while (mo65583.mo6376()) {
                            String text5 = mo65583.getText(m851134);
                            int i37 = m851147;
                            int i38 = m851146;
                            yc3 m95752 = uv2.m9575((int) mo65583.getLong(m851135));
                            String text6 = mo65583.getText(m851136);
                            String text7 = mo65583.getText(m851137);
                            byte[] blob2 = mo65583.getBlob(m851138);
                            kz kzVar2 = kz.f8713;
                            kz m95513 = uv2.m9551(blob2);
                            kz m95514 = uv2.m9551(mo65583.getBlob(m851139));
                            long j9 = mo65583.getLong(m851140);
                            long j10 = mo65583.getLong(m851141);
                            long j11 = mo65583.getLong(m851142);
                            int i39 = (int) mo65583.getLong(m851143);
                            int i40 = m851136;
                            int i41 = m851135;
                            gc O2 = uv2.O((int) mo65583.getLong(m851144));
                            long j12 = mo65583.getLong(m851145);
                            long j13 = mo65583.getLong(i38);
                            long j14 = mo65583.getLong(i37);
                            int i42 = m851148;
                            long j15 = mo65583.getLong(i42);
                            int i43 = m851138;
                            int i44 = m851149;
                            boolean z6 = ((int) mo65583.getLong(i44)) != 0;
                            int i45 = m851137;
                            int i46 = m851150;
                            xs1 m95742 = uv2.m9574((int) mo65583.getLong(i46));
                            m851150 = i46;
                            int i47 = m851151;
                            int i48 = (int) mo65583.getLong(i47);
                            m851151 = i47;
                            int i49 = m851152;
                            int i50 = (int) mo65583.getLong(i49);
                            int i51 = m851153;
                            long j16 = mo65583.getLong(i51);
                            int i52 = m851154;
                            int i53 = (int) mo65583.getLong(i52);
                            int i54 = m851155;
                            int i55 = (int) mo65583.getLong(i54);
                            int i56 = m851156;
                            String text8 = mo65583.isNull(i56) ? null : mo65583.getText(i56);
                            int i57 = m851157;
                            if (mo65583.isNull(i57)) {
                                m851156 = i56;
                                i4 = i54;
                                valueOf2 = null;
                            } else {
                                m851156 = i56;
                                i4 = i54;
                                valueOf2 = Integer.valueOf((int) mo65583.getLong(i57));
                            }
                            if (valueOf2 != null) {
                                bool2 = Boolean.valueOf(valueOf2.intValue() != 0);
                            } else {
                                bool2 = null;
                            }
                            m851153 = i51;
                            int i58 = m851158;
                            op1 m95822 = uv2.m9582((int) mo65583.getLong(i58));
                            int i59 = m851159;
                            jp1 m95872 = uv2.m9587(mo65583.getBlob(i59));
                            m851158 = i58;
                            int i60 = m851160;
                            boolean z7 = ((int) mo65583.getLong(i60)) != 0;
                            m851159 = i59;
                            int i61 = m851161;
                            boolean z8 = ((int) mo65583.getLong(i61)) != 0;
                            int i62 = m851162;
                            boolean z9 = ((int) mo65583.getLong(i62)) != 0;
                            m851161 = i61;
                            int i63 = m851163;
                            int i64 = m851164;
                            int i65 = m851165;
                            m851164 = i64;
                            int i66 = m851166;
                            arrayList.add(new jd3(text5, m95752, text6, text7, m95513, m95514, j9, j10, j11, new gw(m95872, m95822, z7, z8, z9, ((int) mo65583.getLong(i63)) != 0, mo65583.getLong(i64), mo65583.getLong(i65), uv2.m9565(mo65583.getBlob(i66))), i39, O2, j12, j13, j14, j15, z6, m95742, i48, i50, j16, i53, i55, text8, bool2));
                            m851137 = i45;
                            m851149 = i44;
                            m851152 = i49;
                            m851154 = i52;
                            m851155 = i4;
                            m851157 = i57;
                            m851160 = i60;
                            m851162 = i62;
                            m851166 = i66;
                            m851165 = i65;
                            m851163 = i63;
                            m851147 = i37;
                            m851135 = i41;
                            m851136 = i40;
                            m851138 = i43;
                            m851148 = i42;
                            m851146 = i38;
                        }
                        mo65583.close();
                        return arrayList;
                    case 17:
                        n72 n72Var6 = (n72) obj;
                        n72Var6.getClass();
                        mo6558 = n72Var6.mo6558("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                        z = mo6558.mo6376() && ((int) mo6558.getLong(0)) != 0;
                        return Boolean.valueOf(z);
                    case 18:
                        return m6925(obj);
                    case 19:
                        n72 n72Var7 = (n72) obj;
                        n72Var7.getClass();
                        mo65582 = n72Var7.mo6558("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                        mo65582.mo6376();
                        i2 = bd3.m3757(n72Var7);
                        mo65582.close();
                        return Integer.valueOf(i2);
                    default:
                        n72 n72Var8 = (n72) obj;
                        n72Var8.getClass();
                        mo6558 = n72Var8.mo6558("SELECT * FROM workspec WHERE state=1");
                        try {
                            int m851167 = qe3.m8511(mo6558, "id");
                            int m851168 = qe3.m8511(mo6558, "state");
                            int m851169 = qe3.m8511(mo6558, "worker_class_name");
                            int m851170 = qe3.m8511(mo6558, "input_merger_class_name");
                            int m851171 = qe3.m8511(mo6558, "input");
                            int m851172 = qe3.m8511(mo6558, "output");
                            int m851173 = qe3.m8511(mo6558, "initial_delay");
                            int m851174 = qe3.m8511(mo6558, "interval_duration");
                            int m851175 = qe3.m8511(mo6558, "flex_duration");
                            int m851176 = qe3.m8511(mo6558, "run_attempt_count");
                            int m851177 = qe3.m8511(mo6558, "backoff_policy");
                            int m851178 = qe3.m8511(mo6558, "backoff_delay_duration");
                            int m851179 = qe3.m8511(mo6558, "last_enqueue_time");
                            int m851180 = qe3.m8511(mo6558, "minimum_retention_duration");
                            int m851181 = qe3.m8511(mo6558, "schedule_requested_at");
                            int m851182 = qe3.m8511(mo6558, "run_in_foreground");
                            int m851183 = qe3.m8511(mo6558, "out_of_quota_policy");
                            int m851184 = qe3.m8511(mo6558, "period_count");
                            int m851185 = qe3.m8511(mo6558, "generation");
                            int m851186 = qe3.m8511(mo6558, "next_schedule_time_override");
                            int m851187 = qe3.m8511(mo6558, "next_schedule_time_override_generation");
                            int m851188 = qe3.m8511(mo6558, "stop_reason");
                            int m851189 = qe3.m8511(mo6558, "trace_tag");
                            int m851190 = qe3.m8511(mo6558, "backoff_on_system_interruptions");
                            int m851191 = qe3.m8511(mo6558, "required_network_type");
                            int m851192 = qe3.m8511(mo6558, "required_network_request");
                            int m851193 = qe3.m8511(mo6558, "requires_charging");
                            int m851194 = qe3.m8511(mo6558, "requires_device_idle");
                            int m851195 = qe3.m8511(mo6558, "requires_battery_not_low");
                            int m851196 = qe3.m8511(mo6558, "requires_storage_not_low");
                            int m851197 = qe3.m8511(mo6558, "trigger_content_update_delay");
                            int m851198 = qe3.m8511(mo6558, "trigger_max_content_delay");
                            int m851199 = qe3.m8511(mo6558, "content_uri_triggers");
                            arrayList = new ArrayList();
                            while (mo6558.mo6376()) {
                                String text9 = mo6558.getText(m851167);
                                int i67 = m851180;
                                int i68 = m851179;
                                yc3 m95753 = uv2.m9575((int) mo6558.getLong(m851168));
                                String text10 = mo6558.getText(m851169);
                                String text11 = mo6558.getText(m851170);
                                byte[] blob3 = mo6558.getBlob(m851171);
                                kz kzVar3 = kz.f8713;
                                kz m95515 = uv2.m9551(blob3);
                                kz m95516 = uv2.m9551(mo6558.getBlob(m851172));
                                long j17 = mo6558.getLong(m851173);
                                long j18 = mo6558.getLong(m851174);
                                long j19 = mo6558.getLong(m851175);
                                int i69 = (int) mo6558.getLong(m851176);
                                int i70 = m851169;
                                int i71 = m851168;
                                gc O3 = uv2.O((int) mo6558.getLong(m851177));
                                long j20 = mo6558.getLong(m851178);
                                long j21 = mo6558.getLong(i68);
                                long j22 = mo6558.getLong(i67);
                                int i72 = m851181;
                                long j23 = mo6558.getLong(i72);
                                int i73 = m851171;
                                int i74 = m851182;
                                boolean z10 = ((int) mo6558.getLong(i74)) != 0;
                                int i75 = m851170;
                                int i76 = m851183;
                                xs1 m95743 = uv2.m9574((int) mo6558.getLong(i76));
                                m851183 = i76;
                                int i77 = m851184;
                                int i78 = (int) mo6558.getLong(i77);
                                m851184 = i77;
                                int i79 = m851185;
                                int i80 = (int) mo6558.getLong(i79);
                                int i81 = m851186;
                                long j24 = mo6558.getLong(i81);
                                int i82 = m851187;
                                int i83 = (int) mo6558.getLong(i82);
                                int i84 = m851188;
                                int i85 = (int) mo6558.getLong(i84);
                                int i86 = m851189;
                                String text12 = mo6558.isNull(i86) ? null : mo6558.getText(i86);
                                int i87 = m851190;
                                if (mo6558.isNull(i87)) {
                                    m851189 = i86;
                                    i5 = i84;
                                    valueOf3 = null;
                                } else {
                                    m851189 = i86;
                                    i5 = i84;
                                    valueOf3 = Integer.valueOf((int) mo6558.getLong(i87));
                                }
                                if (valueOf3 != null) {
                                    bool3 = Boolean.valueOf(valueOf3.intValue() != 0);
                                } else {
                                    bool3 = null;
                                }
                                m851186 = i81;
                                int i88 = m851191;
                                op1 m95823 = uv2.m9582((int) mo6558.getLong(i88));
                                int i89 = m851192;
                                jp1 m95873 = uv2.m9587(mo6558.getBlob(i89));
                                m851191 = i88;
                                int i90 = m851193;
                                boolean z11 = ((int) mo6558.getLong(i90)) != 0;
                                m851192 = i89;
                                int i91 = m851194;
                                boolean z12 = ((int) mo6558.getLong(i91)) != 0;
                                int i92 = m851195;
                                boolean z13 = ((int) mo6558.getLong(i92)) != 0;
                                m851194 = i91;
                                int i93 = m851196;
                                int i94 = m851197;
                                int i95 = m851198;
                                m851197 = i94;
                                int i96 = m851199;
                                arrayList.add(new jd3(text9, m95753, text10, text11, m95515, m95516, j17, j18, j19, new gw(m95873, m95823, z11, z12, z13, ((int) mo6558.getLong(i93)) != 0, mo6558.getLong(i94), mo6558.getLong(i95), uv2.m9565(mo6558.getBlob(i96))), i69, O3, j20, j21, j22, j23, z10, m95743, i78, i80, j24, i83, i85, text12, bool3));
                                m851170 = i75;
                                m851182 = i74;
                                m851185 = i79;
                                m851187 = i82;
                                m851188 = i5;
                                m851190 = i87;
                                m851193 = i90;
                                m851195 = i92;
                                m851199 = i96;
                                m851198 = i95;
                                m851196 = i93;
                                m851180 = i67;
                                m851168 = i71;
                                m851169 = i70;
                                m851171 = i73;
                                m851181 = i72;
                                m851179 = i68;
                            }
                            return arrayList;
                        } finally {
                        }
                }
            } catch (Throwable th) {
                "state".close();
                throw th;
            }
        } catch (Throwable th2) {
            "schedule_requested_at".close();
            throw th2;
        }
    }
}
