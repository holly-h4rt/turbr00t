package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r21 extends p21 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final r21 f12676 = new p21(1, 0, 1);

    @Override // i.p21
    public final boolean equals(Object obj) {
        if (obj instanceof r21) {
            if (!isEmpty() || !((r21) obj).isEmpty()) {
                r21 r21Var = (r21) obj;
                if (this.f11475 != r21Var.f11475 || this.f11476 != r21Var.f11476) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // i.p21
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f11476 + (this.f11475 * 31);
    }

    @Override // i.p21
    public final boolean isEmpty() {
        return this.f11475 > this.f11476;
    }

    @Override // i.p21
    public final String toString() {
        return this.f11475 + ".." + this.f11476;
    }
}
