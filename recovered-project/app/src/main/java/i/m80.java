package i;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class m80 implements rz1 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f9480 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public volatile Object f9481;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public volatile rz1 f9482;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.rz1, i.m80] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static rz1 m7194(rz1 rz1Var) {
        rz1Var.getClass();
        if (rz1Var instanceof m80) {
            return rz1Var;
        }
        ?? obj = new Object();
        obj.f9481 = f9480;
        obj.f9482 = rz1Var;
        return obj;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Object obj = this.f9481;
        Object obj2 = f9480;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f9481;
                if (obj == obj2) {
                    obj = this.f9482.get();
                    Object obj3 = this.f9481;
                    if (obj3 != obj2 && obj3 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f9481 = obj;
                    this.f9482 = null;
                }
            }
        }
        return obj;
    }
}
