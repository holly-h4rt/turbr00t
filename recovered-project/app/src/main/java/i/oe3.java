package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class oe3 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ z32 f10688;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10689 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ z32 f10690;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ z32 f10691;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ b22 f10692;

    public /* synthetic */ oe3(b22 b22Var, z32 z32Var, z32 z32Var2, z32 z32Var3) {
        this.f10692 = b22Var;
        this.f10690 = z32Var;
        this.f10691 = z32Var2;
        this.f10688 = z32Var3;
    }

    public /* synthetic */ oe3(z32 z32Var, b22 b22Var, z32 z32Var2, z32 z32Var3) {
        this.f10690 = z32Var;
        this.f10692 = b22Var;
        this.f10691 = z32Var2;
        this.f10688 = z32Var3;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object valueOf;
        int i2 = this.f10689;
        zw2 zw2Var = zw2.f17509;
        z32 z32Var = this.f10688;
        z32 z32Var2 = this.f10691;
        b22 b22Var = this.f10692;
        z32 z32Var3 = this.f10690;
        int intValue = ((Integer) obj).intValue();
        long longValue = ((Long) obj2).longValue();
        if (i2 != 0) {
            if (intValue != 1) {
                return zw2Var;
            }
            if (z32Var3.f17119 != null) {
                str = "bad zip: NTFS extra attribute tag 0x0001 repeated";
            } else {
                if (longValue == 24) {
                    z32Var3.f17119 = Long.valueOf(b22Var.m3605());
                    z32Var2.f17119 = Long.valueOf(b22Var.m3605());
                    valueOf = Long.valueOf(b22Var.m3605());
                    z32Var.f17119 = valueOf;
                    return zw2Var;
                }
                str = "bad zip: NTFS extra attribute tag 0x0001 size != 24";
            }
            vk0.m9708(str);
            return null;
        }
        if (intValue != 21589) {
            return zw2Var;
        }
        if (longValue >= 1) {
            byte readByte = b22Var.readByte();
            boolean z = (readByte & 1) == 1;
            boolean z2 = (readByte & 2) == 2;
            boolean z3 = (readByte & 4) == 4;
            long j = z ? 5L : 1L;
            if (z2) {
                j += 4;
            }
            if (z3) {
                j += 4;
            }
            if (longValue >= j) {
                if (z) {
                    z32Var3.f17119 = Integer.valueOf(b22Var.m3604());
                }
                if (z2) {
                    z32Var2.f17119 = Integer.valueOf(b22Var.m3604());
                }
                if (!z3) {
                    return zw2Var;
                }
                valueOf = Integer.valueOf(b22Var.m3604());
                z32Var.f17119 = valueOf;
                return zw2Var;
            }
        }
        str = "bad zip: extended timestamp extra too short";
        vk0.m9708(str);
        return null;
    }
}
