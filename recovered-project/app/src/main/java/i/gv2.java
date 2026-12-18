package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gv2 implements lu2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6348;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Class f6349;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ku2 f6350;

    public /* synthetic */ gv2(Class cls, ku2 ku2Var, int i2) {
        this.f6348 = i2;
        this.f6349 = cls;
        this.f6350 = ku2Var;
    }

    public final String toString() {
        int i2 = this.f6348;
        ku2 ku2Var = this.f6350;
        Class cls = this.f6349;
        StringBuilder sb = i2 != 0 ? new StringBuilder("Factory[typeHierarchy=") : new StringBuilder("Factory[type=");
        sb.append(cls.getName());
        sb.append(",adapter=");
        sb.append(ku2Var);
        sb.append("]");
        return sb.toString();
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        int i2 = this.f6348;
        Class cls = this.f6349;
        if (i2 == 0) {
            if (yv2Var.getRawType() == cls) {
                return this.f6350;
            }
            return null;
        }
        Class<?> rawType = yv2Var.getRawType();
        if (cls.isAssignableFrom(rawType)) {
            return new jr(this, rawType);
        }
        return null;
    }
}
