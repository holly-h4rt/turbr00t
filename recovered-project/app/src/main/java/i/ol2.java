package i;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ol2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final List f10789;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final List f10790;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f10791;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10792;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10793;

    public ol2(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f10792 = str;
        this.f10791 = str2;
        this.f10793 = str3;
        this.f10790 = list;
        this.f10789 = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ol2) {
            ol2 ol2Var = (ol2) obj;
            if (y21.m9980(this.f10792, ol2Var.f10792) && y21.m9980(this.f10791, ol2Var.f10791) && y21.m9980(this.f10793, ol2Var.f10793) && this.f10790.equals(ol2Var.f10790)) {
                return this.f10789.equals(ol2Var.f10789);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10789.hashCode() + ((this.f10790.hashCode() + vs1.m9747(vs1.m9747(this.f10792.hashCode() * 31, 31, this.f10791), 31, this.f10793)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.f10792);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.f10791);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.f10793);
        sb.append("',\n            |   columnNames = {");
        dj2.m4850(lr.m6817(lr.m6834(this.f10790), ",", null, null, null, 62));
        dj2.m4850("},");
        zw2 zw2Var = zw2.f17509;
        sb.append(zw2Var);
        sb.append("\n            |   referenceColumnNames = {");
        dj2.m4850(lr.m6817(lr.m6834(this.f10789), ",", null, null, null, 62));
        dj2.m4850(" }");
        sb.append(zw2Var);
        sb.append("\n            |}\n        ");
        return dj2.m4850(dj2.m4848(sb.toString()));
    }
}
