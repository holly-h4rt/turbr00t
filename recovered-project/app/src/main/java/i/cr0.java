package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cr0 implements ol1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final cr0 f3828 = new cr0(0);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3829;

    public /* synthetic */ cr0(int i2) {
        this.f3829 = i2;
    }

    @Override // i.ol1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean mo4061(Class cls) {
        if (this.f3829 != 0) {
            return false;
        }
        return fr0.class.isAssignableFrom(cls);
    }

    @Override // i.ol1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final o12 mo4062(Class cls) {
        if (this.f3829 != 0) {
            throw new IllegalStateException("This should never be called.");
        }
        if (fr0.class.isAssignableFrom(cls)) {
            try {
                return (o12) fr0.m5433(cls.asSubclass(fr0.class)).mo5439(3);
            } catch (Exception e) {
                jk.m6320("Unable to get message info for ".concat(cls.getName()), e);
            }
        } else {
            jk.m6316("Unsupported message type: ".concat(cls.getName()));
        }
        return null;
    }
}
