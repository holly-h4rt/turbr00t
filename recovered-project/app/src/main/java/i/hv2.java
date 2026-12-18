package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hv2 implements lu2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Class f6867;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Class f6868;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ku2 f6869;

    public hv2(Class cls, Class cls2, ku2 ku2Var) {
        this.f6867 = cls;
        this.f6868 = cls2;
        this.f6869 = ku2Var;
    }

    public final String toString() {
        return "Factory[type=" + this.f6868.getName() + "+" + this.f6867.getName() + ",adapter=" + this.f6869 + "]";
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Class rawType = yv2Var.getRawType();
        if (rawType == this.f6867 || rawType == this.f6868) {
            return this.f6869;
        }
        return null;
    }
}
