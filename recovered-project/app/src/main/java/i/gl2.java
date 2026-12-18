package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gl2 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6235;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f6236;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f6237;

    public /* synthetic */ gl2(int i2, String str) {
        this.f6235 = 2;
        this.f6237 = i2;
        this.f6236 = str;
    }

    public /* synthetic */ gl2(String str, int i2, int i3) {
        this.f6235 = i3;
        this.f6236 = str;
        this.f6237 = i2;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        p72 mo6558;
        int i2 = this.f6235;
        Object obj2 = zw2.f17509;
        String str = this.f6236;
        int i3 = this.f6237;
        n72 n72Var = (n72) obj;
        n72Var.getClass();
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    mo6558 = n72Var.mo6558("UPDATE workspec SET stop_reason=? WHERE id=?");
                    mo6558.mo6373(1, i3);
                    mo6558.mo6375(2, str);
                } else {
                    mo6558 = n72Var.mo6558("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                    mo6558.mo6375(1, str);
                    mo6558.mo6373(2, i3);
                }
                mo6558.mo6376();
            } else {
                mo6558 = n72Var.mo6558("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                mo6558.mo6375(1, str);
                mo6558.mo6373(2, i3);
                obj2 = mo6558.mo6376() ? new fl2(mo6558.getText(qe3.m8511(mo6558, "work_spec_id")), (int) mo6558.getLong(qe3.m8511(mo6558, "generation")), (int) mo6558.getLong(qe3.m8511(mo6558, "system_id"))) : null;
            }
            mo6558.close();
            return obj2;
        } catch (Throwable th) {
            n72Var.close();
            throw th;
        }
    }
}
