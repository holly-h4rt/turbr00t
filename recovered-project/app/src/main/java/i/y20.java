package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y20 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16514;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f16515;

    public /* synthetic */ y20(String str, int i2) {
        this.f16514 = i2;
        this.f16515 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x045a, code lost:
    
        if (((int) r1.getLong(0)) != 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x047c, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x047a, code lost:
    
        if (((int) r1.getLong(0)) != 0) goto L142;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v0, types: [i.zw2] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r6v37, types: [java.lang.Object, i.id3] */
    @Override // i.mq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        p72 mo6558;
        p72 mo65582;
        Object valueOf;
        n72 n72Var;
        String str;
        Boolean bool;
        n72 n72Var2;
        String str2;
        n72 n72Var3;
        String str3;
        p72 mo65583;
        ?? r1 = this.f16514;
        Object obj2 = zw2.f17509;
        String str4 = this.f16515;
        boolean z = false;
        try {
            switch (r1) {
                case 0:
                    n72 n72Var4 = (n72) obj;
                    n72Var4.getClass();
                    mo6558 = n72Var4.mo6558("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        obj2.add(mo6558.getText(0));
                    }
                    mo6558.close();
                    return obj2;
                case 1:
                    n72 n72Var5 = (n72) obj;
                    n72Var5.getClass();
                    mo65582 = n72Var5.mo6558("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    mo65582.mo6375(1, str4);
                    if (mo65582.mo6376()) {
                        break;
                    }
                    z = false;
                    mo65582.close();
                    return Boolean.valueOf(z);
                case 2:
                    n72 n72Var6 = (n72) obj;
                    n72Var6.getClass();
                    mo65582 = n72Var6.mo6558("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    mo65582.mo6375(1, str4);
                    if (mo65582.mo6376()) {
                        break;
                    }
                    z = false;
                    mo65582.close();
                    return Boolean.valueOf(z);
                case 3:
                    n72 n72Var7 = (n72) obj;
                    n72Var7.getClass();
                    mo6558 = n72Var7.mo6558("SELECT long_value FROM Preference where `key`=?");
                    mo6558.mo6375(1, str4);
                    if (mo6558.mo6376() && !mo6558.isNull(0)) {
                        valueOf = Long.valueOf(mo6558.getLong(0));
                        obj2 = valueOf;
                        mo6558.close();
                        return obj2;
                    }
                    obj2 = 0;
                    mo6558.close();
                    return obj2;
                case 4:
                    String str5 = (String) obj;
                    str5.getClass();
                    return cj2.m3980(str5) ? str5.length() >= str4.length() ? str5 : str4 : str4.concat(str5);
                case 5:
                    n72Var = (n72) obj;
                    n72Var.getClass();
                    str = "DELETE FROM SystemIdInfo where work_spec_id=?";
                    mo6558 = n72Var.mo6558(str);
                    mo6558.mo6375(1, str4);
                    mo6558.mo6376();
                    mo6558.close();
                    return obj2;
                case 6:
                    n72 n72Var8 = (n72) obj;
                    n72Var8.getClass();
                    mo6558 = n72Var8.mo6558("SELECT name FROM workname WHERE work_spec_id=?");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        obj2.add(mo6558.getText(0));
                    }
                    mo6558.close();
                    return obj2;
                case 7:
                    n72Var = (n72) obj;
                    n72Var.getClass();
                    str = "DELETE from WorkProgress where work_spec_id=?";
                    mo6558 = n72Var.mo6558(str);
                    mo6558.mo6375(1, str4);
                    mo6558.mo6376();
                    mo6558.close();
                    return obj2;
                case 8:
                    n72 n72Var9 = (n72) obj;
                    n72Var9.getClass();
                    mo6558 = n72Var9.mo6558("SELECT * FROM workspec WHERE id=?");
                    mo6558.mo6375(1, str4);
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
                    if (mo6558.mo6376()) {
                        String text = mo6558.getText(m8511);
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
                        int i2 = (int) mo6558.getLong(m851110);
                        gc O = uv2.O((int) mo6558.getLong(m851111));
                        long j4 = mo6558.getLong(m851112);
                        long j5 = mo6558.getLong(m851113);
                        long j6 = mo6558.getLong(m851114);
                        long j7 = mo6558.getLong(m851115);
                        boolean z2 = ((int) mo6558.getLong(m851116)) != 0;
                        xs1 m9574 = uv2.m9574((int) mo6558.getLong(m851117));
                        int i3 = (int) mo6558.getLong(m851118);
                        int i4 = (int) mo6558.getLong(m851119);
                        long j8 = mo6558.getLong(m851120);
                        int i5 = (int) mo6558.getLong(m851121);
                        int i6 = (int) mo6558.getLong(m851122);
                        String text4 = mo6558.isNull(m851123) ? null : mo6558.getText(m851123);
                        Integer valueOf2 = mo6558.isNull(m851124) ? null : Integer.valueOf((int) mo6558.getLong(m851124));
                        if (valueOf2 != null) {
                            bool = Boolean.valueOf(valueOf2.intValue() != 0);
                        } else {
                            bool = null;
                        }
                        obj2 = new jd3(text, m9575, text2, text3, m9551, m95512, j, j2, j3, new gw(uv2.m9587(mo6558.getBlob(m851126)), uv2.m9582((int) mo6558.getLong(m851125)), ((int) mo6558.getLong(m851127)) != 0, ((int) mo6558.getLong(m851128)) != 0, ((int) mo6558.getLong(m851129)) != 0, ((int) mo6558.getLong(m851130)) != 0, mo6558.getLong(m851131), mo6558.getLong(m851132), uv2.m9565(mo6558.getBlob(m851133))), i2, O, j4, j5, j6, j7, z2, m9574, i3, i4, j8, i5, i6, text4, bool);
                        mo6558.close();
                        return obj2;
                    }
                    obj2 = 0;
                    mo6558.close();
                    return obj2;
                case 9:
                    n72 n72Var10 = (n72) obj;
                    n72Var10.getClass();
                    mo6558 = n72Var10.mo6558("SELECT state FROM workspec WHERE id=?");
                    mo6558.mo6375(1, str4);
                    if (mo6558.mo6376()) {
                        Integer valueOf3 = mo6558.isNull(0) ? null : Integer.valueOf((int) mo6558.getLong(0));
                        if (valueOf3 != null) {
                            valueOf = uv2.m9575(valueOf3.intValue());
                            obj2 = valueOf;
                            mo6558.close();
                            return obj2;
                        }
                    }
                    obj2 = 0;
                    mo6558.close();
                    return obj2;
                case 10:
                    n72Var2 = (n72) obj;
                    n72Var2.getClass();
                    str2 = "DELETE FROM workspec WHERE id=?";
                    mo6558 = n72Var2.mo6558(str2);
                    mo6558.mo6375(1, str4);
                    mo6558.mo6376();
                    mo6558.close();
                    return obj2;
                case 11:
                    n72 n72Var11 = (n72) obj;
                    n72Var11.getClass();
                    mo6558 = n72Var11.mo6558("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        String text5 = mo6558.getText(0);
                        yc3 m95752 = uv2.m9575((int) mo6558.getLong(1));
                        text5.getClass();
                        ?? obj3 = new Object();
                        obj3.f7226 = text5;
                        obj3.f7225 = m95752;
                        obj2.add(obj3);
                    }
                    mo6558.close();
                    return obj2;
                case 12:
                    n72 n72Var12 = (n72) obj;
                    n72Var12.getClass();
                    mo6558 = n72Var12.mo6558("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        obj2.add(mo6558.getText(0));
                    }
                    mo6558.close();
                    return obj2;
                case 13:
                    n72Var3 = (n72) obj;
                    n72Var3.getClass();
                    str3 = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
                    mo65583 = n72Var3.mo6558(str3);
                    try {
                        mo65583.mo6375(1, str4);
                        mo65583.mo6376();
                        int m3757 = bd3.m3757(n72Var3);
                        mo65583.close();
                        return Integer.valueOf(m3757);
                    } catch (Throwable th) {
                        mo65583.close();
                        throw th;
                    }
                case 14:
                    n72 n72Var13 = (n72) obj;
                    n72Var13.getClass();
                    mo65582 = n72Var13.mo6558("SELECT COUNT(*) > 0 FROM workspec WHERE id=? AND state=0 AND schedule_requested_at<>-1");
                    mo65582.mo6375(1, str4);
                    if (mo65582.mo6376() && ((int) mo65582.getLong(0)) != 0) {
                        z = true;
                    }
                    mo65582.close();
                    return Boolean.valueOf(z);
                case 15:
                    n72Var3 = (n72) obj;
                    n72Var3.getClass();
                    str3 = "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
                    mo65583 = n72Var3.mo6558(str3);
                    mo65583.mo6375(1, str4);
                    mo65583.mo6376();
                    int m37572 = bd3.m3757(n72Var3);
                    mo65583.close();
                    return Integer.valueOf(m37572);
                case 16:
                    n72Var2 = (n72) obj;
                    n72Var2.getClass();
                    str2 = "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
                    mo6558 = n72Var2.mo6558(str2);
                    mo6558.mo6375(1, str4);
                    mo6558.mo6376();
                    mo6558.close();
                    return obj2;
                case 17:
                    n72 n72Var14 = (n72) obj;
                    n72Var14.getClass();
                    mo6558 = n72Var14.mo6558("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        byte[] blob2 = mo6558.getBlob(0);
                        kz kzVar2 = kz.f8713;
                        obj2.add(uv2.m9551(blob2));
                    }
                    mo6558.close();
                    return obj2;
                case 18:
                    n72Var3 = (n72) obj;
                    n72Var3.getClass();
                    str3 = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
                    mo65583 = n72Var3.mo6558(str3);
                    mo65583.mo6375(1, str4);
                    mo65583.mo6376();
                    int m375722 = bd3.m3757(n72Var3);
                    mo65583.close();
                    return Integer.valueOf(m375722);
                case 19:
                    n72 n72Var15 = (n72) obj;
                    n72Var15.getClass();
                    mo6558 = n72Var15.mo6558("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                    mo6558.mo6375(1, str4);
                    obj2 = new ArrayList();
                    while (mo6558.mo6376()) {
                        obj2.add(mo6558.getText(0));
                    }
                    mo6558.close();
                    return obj2;
                default:
                    n72Var2 = (n72) obj;
                    n72Var2.getClass();
                    str2 = "DELETE FROM worktag WHERE work_spec_id=?";
                    mo6558 = n72Var2.mo6558(str2);
                    mo6558.mo6375(1, str4);
                    mo6558.mo6376();
                    mo6558.close();
                    return obj2;
            }
        } catch (Throwable th2) {
            r1.close();
            throw th2;
        }
    }
}
