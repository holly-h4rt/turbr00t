package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class kd3 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8352;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ long f8353;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f8354;

    public /* synthetic */ kd3(String str, int i2, long j) {
        this.f8352 = i2;
        this.f8353 = j;
        this.f8354 = str;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        p72 mo6558;
        int i2 = this.f8352;
        String str = this.f8354;
        long j = this.f8353;
        n72 n72Var = (n72) obj;
        n72Var.getClass();
        if (i2 == 0) {
            mo6558 = n72Var.mo6558("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
            try {
                mo6558.mo6373(1, j);
                mo6558.mo6375(2, str);
                mo6558.mo6376();
                mo6558.close();
                return zw2.f17509;
            } finally {
            }
        }
        mo6558 = n72Var.mo6558("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
        try {
            mo6558.mo6373(1, j);
            mo6558.mo6375(2, str);
            mo6558.mo6376();
            int m3757 = bd3.m3757(n72Var);
            mo6558.close();
            return Integer.valueOf(m3757);
        } finally {
        }
    }
}
