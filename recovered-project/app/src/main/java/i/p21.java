package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class p21 implements Iterable, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f11475;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f11476;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f11477;

    public p21(int i2, int i3, int i4) {
        if (i4 == 0) {
            jk.m6316("Step must be non-zero.");
            throw null;
        }
        if (i4 == Integer.MIN_VALUE) {
            jk.m6316("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f11475 = i2;
        this.f11476 = qe3.m8507(i2, i3, i4);
        this.f11477 = i4;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p21) {
            if (!isEmpty() || !((p21) obj).isEmpty()) {
                p21 p21Var = (p21) obj;
                if (this.f11475 != p21Var.f11475 || this.f11476 != p21Var.f11476 || this.f11477 != p21Var.f11477) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f11477 + (((this.f11475 * 31) + this.f11476) * 31);
    }

    public boolean isEmpty() {
        int i2 = this.f11476;
        int i3 = this.f11477;
        int i4 = this.f11475;
        if (i3 > 0) {
            if (i4 <= i2) {
                return false;
            }
        } else if (i4 >= i2) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new q21(this.f11475, this.f11476, this.f11477);
    }

    public String toString() {
        int i2 = this.f11476;
        int i3 = this.f11477;
        int i4 = this.f11475;
        StringBuilder sb = new StringBuilder();
        sb.append(i4);
        if (i3 > 0) {
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
