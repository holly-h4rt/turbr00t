package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qp extends op {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final char f12421;

    public qp(char c) {
        this.f12421 = c;
    }

    public final String toString() {
        return "CharMatcher.is('" + qk0.m8565(this.f12421) + "')";
    }

    @Override // i.qk0
    /* renamed from: ۦۘۗ */
    public final String mo7562(String str) {
        return str.toString().replace(this.f12421, '.');
    }

    @Override // i.qk0
    /* renamed from: ۦۘۨ */
    public final boolean mo7308(char c) {
        return c == this.f12421;
    }
}
