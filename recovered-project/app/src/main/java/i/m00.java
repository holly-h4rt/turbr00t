package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m00 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final zh2 f9282;

    public m00() {
        this.f9282 = new zh2(qw2.f12561);
    }

    public m00(int i2) {
        this.f9282 = new zh2(new int[i2]);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public wh2 m7145() {
        return (wh2) this.f9282.m10365();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7146(ut2 ut2Var, cx cxVar) {
        mr1 mr1Var;
        int i2;
        if (cxVar instanceof mr1) {
            mr1Var = (mr1) cxVar;
            int i3 = mr1Var.f9824;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mr1Var.f9824 = i3 - Integer.MIN_VALUE;
                Object obj = mr1Var.f9822;
                i2 = mr1Var.f9824;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    mr1Var.f9824 = 1;
                    this.f9282.mo3458(ut2Var, mr1Var);
                    return;
                } else if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return;
                } else {
                    qk0.m8597(obj);
                    throw new RuntimeException();
                }
            }
        }
        mr1Var = new mr1(this, cxVar);
        Object obj2 = mr1Var.f9822;
        i2 = mr1Var.f9824;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r6.f15783 > r2.f15783) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Type inference failed for: r3v4, types: [i.ne0] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m7147(wh2 wh2Var) {
        zh2 zh2Var;
        Object m10365;
        wh2 wh2Var2;
        wh2Var.getClass();
        do {
            zh2Var = this.f9282;
            m10365 = zh2Var.m10365();
            wh2Var2 = (wh2) m10365;
            if (!(wh2Var2 instanceof r12 ? true : y21.m9980(wh2Var2, qw2.f12561))) {
                if (!(wh2Var2 instanceof lz)) {
                    if (!(wh2Var2 instanceof ek0)) {
                        jw0.m6365();
                        return;
                    }
                }
                ?? r3 = uv2.f14893;
                if (m10365 == null) {
                    m10365 = r3;
                }
                if (wh2Var2 == null) {
                    wh2Var2 = r3;
                }
            }
            wh2Var2 = wh2Var;
            ?? r32 = uv2.f14893;
            if (m10365 == null) {
            }
            if (wh2Var2 == null) {
            }
        } while (!zh2Var.m10366(m10365, wh2Var2));
    }
}
