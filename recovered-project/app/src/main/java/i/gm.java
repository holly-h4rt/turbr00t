package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gm {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f6239;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f6240;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public ArrayList f6241 = null;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public ArrayList f6238 = null;

    public gm(int i2, String str) {
        this.f6240 = 0;
        this.f6239 = null;
        this.f6240 = i2 == 0 ? 1 : i2;
        this.f6239 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        int i2 = this.f6240;
        if (i2 != 2) {
            str3 = i2 == 3 ? "+ " : "> ";
            str = this.f6239;
            if (str == null) {
                str = "*";
            }
            sb.append(str);
            arrayList = this.f6241;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    am amVar = (am) it.next();
                    sb.append('[');
                    String str4 = amVar.f2781;
                    String str5 = amVar.f2782;
                    sb.append(str4);
                    int m9748 = vs1.m9748(amVar.f2780);
                    if (m9748 != 1) {
                        if (m9748 == 2) {
                            str2 = "~=";
                        } else if (m9748 == 3) {
                            str2 = "|=";
                        } else {
                            sb.append(']');
                        }
                        sb.append(str2);
                    } else {
                        sb.append('=');
                    }
                    sb.append(str5);
                    sb.append(']');
                }
            }
            arrayList2 = this.f6238;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str6 = (String) it2.next();
                    sb.append(':');
                    sb.append(str6);
                }
            }
            return sb.toString();
        }
        sb.append(str3);
        str = this.f6239;
        if (str == null) {
        }
        sb.append(str);
        arrayList = this.f6241;
        if (arrayList != null) {
        }
        arrayList2 = this.f6238;
        if (arrayList2 != null) {
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [i.am, java.lang.Object] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5680(int i2, String str, String str2) {
        ArrayList arrayList = this.f6241;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f6241 = arrayList;
        }
        ?? obj = new Object();
        obj.f2781 = str;
        obj.f2780 = i2;
        obj.f2782 = str2;
        arrayList.add(obj);
    }
}
