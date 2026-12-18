package i;

import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nl2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f10293;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f10294;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f10295;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int f10296;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f10297;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10298;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f10299;

    public nl2(String str, String str2, boolean z, int i2, String str3, int i3) {
        str.getClass();
        str2.getClass();
        this.f10298 = str;
        this.f10297 = str2;
        this.f10299 = z;
        this.f10295 = i2;
        this.f10293 = str3;
        this.f10294 = i3;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.f10296 = cj2.m3985("INT", upperCase) ? 3 : (cj2.m3985("CHAR", upperCase) || cj2.m3985("CLOB", upperCase) || cj2.m3985("TEXT", upperCase)) ? 2 : cj2.m3985("BLOB", upperCase) ? 5 : (cj2.m3985("REAL", upperCase) || cj2.m3985("FLOA", upperCase) || cj2.m3985("DOUB", upperCase)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nl2) {
            boolean z = this.f10295 > 0;
            nl2 nl2Var = (nl2) obj;
            int i2 = nl2Var.f10294;
            if (z == (nl2Var.f10295 > 0) && y21.m9980(this.f10298, nl2Var.f10298) && this.f10299 == nl2Var.f10299) {
                String str = nl2Var.f10293;
                int i3 = this.f10294;
                String str2 = this.f10293;
                if ((i3 != 1 || i2 != 2 || str2 == null || qk0.m8555(str2, str)) && ((i3 != 2 || i2 != 1 || str == null || qk0.m8555(str, str2)) && ((i3 == 0 || i3 != i2 || (str2 == null ? str == null : qk0.m8555(str2, str))) && this.f10296 == nl2Var.f10296))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f10298.hashCode() * 31) + this.f10296) * 31) + (this.f10299 ? 1231 : 1237)) * 31) + this.f10295;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.f10298);
        sb.append("',\n            |   type = '");
        sb.append(this.f10297);
        sb.append("',\n            |   affinity = '");
        sb.append(this.f10296);
        sb.append("',\n            |   notNull = '");
        sb.append(this.f10299);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.f10295);
        sb.append("',\n            |   defaultValue = '");
        String str = this.f10293;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return dj2.m4850(dj2.m4848(sb.toString()));
    }
}
