package i;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lo {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final lo f9062 = new lo(lr.m6850(new ArrayList()), null);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final b23 f9063;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Set f9064;

    public lo(Set set, b23 b23Var) {
        this.f9064 = set;
        this.f9063 = b23Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lo) {
            lo loVar = (lo) obj;
            if (loVar.f9064.equals(this.f9064) && y21.m9980(loVar.f9063, this.f9063)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f9064.hashCode() + 1517) * 41;
        b23 b23Var = this.f9063;
        return hashCode + (b23Var != null ? b23Var.hashCode() : 0);
    }
}
