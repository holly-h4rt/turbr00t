package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fx1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Long f5798;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f5799;

    public fx1(String str, Long l) {
        this.f5799 = str;
        this.f5798 = l;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fx1) {
                fx1 fx1Var = (fx1) obj;
                if (!this.f5799.equals(fx1Var.f5799) || !this.f5798.equals(fx1Var.f5798)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f5798.hashCode() + (this.f5799.hashCode() * 31);
    }

    public final String toString() {
        return "Preference(key=" + this.f5799 + ", value=" + this.f5798 + ")";
    }
}
