package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ac implements w63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2662;

    public /* synthetic */ ac(int i2) {
        this.f2662 = i2;
    }

    @Override // i.w63
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final t63 mo3436(Class cls) {
        int i2 = this.f2662;
        if (i2 != 0) {
            return i2 != 1 ? new ya1() : new androidx.fragment.app.u(true);
        }
        if (!cls.isAssignableFrom(zb.class)) {
            jk.m6316("Unknown ViewModel class");
            return null;
        }
        xy1.f16456.getClass();
        xy1 xy1Var = (xy1) wy1.f15944.getValue();
        sb.f13419.getClass();
        return new zb(xy1Var, (sb) rb.f12843.getValue());
    }
}
