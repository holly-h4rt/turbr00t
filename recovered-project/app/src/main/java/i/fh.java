package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fh {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final CharSequence f5602;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f5603;

    public fh(int i2, CharSequence charSequence) {
        this.f5603 = i2;
        this.f5602 = charSequence;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fh) {
            fh fhVar = (fh) obj;
            if (this.f5603 == fhVar.f5603) {
                CharSequence charSequence = fhVar.f5602;
                CharSequence charSequence2 = this.f5602;
                String charSequence3 = charSequence2 != null ? charSequence2.toString() : null;
                String charSequence4 = charSequence != null ? charSequence.toString() : null;
                if (charSequence3 != null ? charSequence3.equals(charSequence4) : charSequence4 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f5603);
        CharSequence charSequence = this.f5602;
        return Arrays.hashCode(new Object[]{valueOf, charSequence != null ? charSequence.toString() : null});
    }
}
