package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class d51 extends kb1 implements x70, t11 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public i51 f4231;

    public a51 getParent() {
        return m4757();
    }

    @Override // i.t11
    public final boolean isActive() {
        return true;
    }

    @Override // i.kb1
    public final String toString() {
        return getClass().getSimpleName() + '@' + e10.m5020(this) + "[job@" + e10.m5020(m4757()) + ']';
    }

    /* renamed from: ۥۡ۬ۗ */
    public abstract boolean mo4050();

    /* renamed from: ۦۖۖ */
    public abstract void mo4051(Throwable th);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final i51 m4757() {
        i51 i51Var = this.f4231;
        if (i51Var != null) {
            return i51Var;
        }
        y21.m10008("job");
        throw null;
    }

    @Override // i.t11
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final yp1 mo4758() {
        return null;
    }

    @Override // i.x70
    /* renamed from: ۦۖ۬ */
    public final void mo3544() {
        m4757().m6011(this);
    }
}
