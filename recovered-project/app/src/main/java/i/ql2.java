package i;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ql2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Set f12387;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Map f12388;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f12389;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Set f12390;

    public ql2(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.f12389 = str;
        this.f12388 = map;
        this.f12390 = abstractSet;
        this.f12387 = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this != obj) {
            if (obj instanceof ql2) {
                ql2 ql2Var = (ql2) obj;
                if (this.f12389.equals(ql2Var.f12389) && this.f12388.equals(ql2Var.f12388) && y21.m9980(this.f12390, ql2Var.f12390)) {
                    Set set2 = this.f12387;
                    if (set2 != null && (set = ql2Var.f12387) != null) {
                        return set2.equals(set);
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f12390.hashCode() + ((this.f12388.hashCode() + (this.f12389.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.f12389);
        sb.append("',\n            |    columns = {");
        sb.append(qk0.m8552(lr.m6832(this.f12388.values(), new i6(13))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(qk0.m8552(this.f12390));
        sb.append("\n            |    indices = {");
        Set set = this.f12387;
        sb.append(qk0.m8552(set != null ? lr.m6832(set, new i6(14)) : xf0.f16260));
        sb.append("\n            |}\n        ");
        return dj2.m4848(sb.toString());
    }
}
