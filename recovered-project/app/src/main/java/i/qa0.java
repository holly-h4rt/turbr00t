package i;

import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qa0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f12146;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12147;

    public qa0(String str, long j) {
        this.f12147 = str.toUpperCase(Locale.ROOT);
        this.f12146 = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qa0) {
            qa0 qa0Var = (qa0) obj;
            if (qa0Var.f12146 == this.f12146 && qa0Var.f12147.equals(this.f12147)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f12147.hashCode() * 31;
        long j = this.f12146;
        return hashCode + ((int) (j ^ (j >>> 32)));
    }
}
