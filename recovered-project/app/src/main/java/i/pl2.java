package i;

import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pl2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f11739;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f11740;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f11741;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List f11742;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public pl2(List list, List list2, String str, boolean z) {
        str.getClass();
        this.f11741 = str;
        this.f11740 = z;
        this.f11742 = list;
        this.f11739 = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                list2.add("ASC");
            }
        }
        this.f11739 = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pl2) {
            pl2 pl2Var = (pl2) obj;
            String str = pl2Var.f11741;
            if (this.f11740 == pl2Var.f11740 && this.f11742.equals(pl2Var.f11742) && y21.m9980(this.f11739, pl2Var.f11739)) {
                String str2 = this.f11741;
                return jj2.m6307(str2, "index_", false) ? jj2.m6307(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11741;
        return this.f11739.hashCode() + ((this.f11742.hashCode() + ((((jj2.m6307(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f11740 ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.f11741);
        sb.append("',\n            |   unique = '");
        sb.append(this.f11740);
        sb.append("',\n            |   columns = {");
        dj2.m4850(lr.m6817(this.f11742, ",", null, null, null, 62));
        dj2.m4850("},");
        zw2 zw2Var = zw2.f17509;
        sb.append(zw2Var);
        sb.append("\n            |   orders = {");
        dj2.m4850(lr.m6817(this.f11739, ",", null, null, null, 62));
        dj2.m4850(" }");
        sb.append(zw2Var);
        sb.append("\n            |}\n        ");
        return dj2.m4850(dj2.m4848(sb.toString()));
    }
}
