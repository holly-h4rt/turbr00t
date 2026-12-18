package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wg1 implements ol1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ol1[] f15751;

    @Override // i.ol1
    /* renamed from: ۦۖۨ */
    public final boolean mo4061(Class cls) {
        for (ol1 ol1Var : this.f15751) {
            if (ol1Var.mo4061(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // i.ol1
    /* renamed from: ۦۖ۫ */
    public final o12 mo4062(Class cls) {
        for (ol1 ol1Var : this.f15751) {
            if (ol1Var.mo4061(cls)) {
                return ol1Var.mo4062(cls);
            }
        }
        jw0.m6358("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
