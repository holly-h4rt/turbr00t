package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class dj2 extends uv2 {
    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static String m4848(String str) {
        if (cj2.m3980("|")) {
            jk.m6316("marginPrefix must be non-blank string.");
            return null;
        }
        List m3981 = cj2.m3981(str);
        int length = str.length();
        m3981.size();
        int size = m3981.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : m3981) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            String str2 = (String) obj;
            if ((i2 == 0 || i2 == size) && cj2.m3980(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    if (!y21.m9991(str2.charAt(i4))) {
                        break;
                    }
                    i4++;
                }
                String substring = (i4 == -1 || !jj2.m6309(str2, i4, "|", false)) ? null : str2.substring(i4 + 1);
                if (substring != null) {
                    str2 = substring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        lr.m6820(arrayList, sb, "\n", null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor);
        return sb.toString();
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static String m4849(String str) {
        int i2;
        Comparable comparable;
        String str2;
        List m3981 = cj2.m3981(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m3981) {
            if (!cj2.m3980((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            int length = str3.length();
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                if (!y21.m9991(str3.charAt(i2))) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                i2 = str3.length();
            }
            arrayList2.add(Integer.valueOf(i2));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        m3981.size();
        int size = m3981.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : m3981) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            String str4 = (String) obj2;
            if ((i2 == 0 || i2 == size) && cj2.m3980(str4)) {
                str2 = null;
            } else {
                str4.getClass();
                if (intValue < 0) {
                    jk.m6317(f30.m5269(intValue, "Requested character count ", " is less than zero."));
                    return null;
                }
                int length3 = str4.length();
                if (intValue <= length3) {
                    length3 = intValue;
                }
                str2 = str4.substring(length3);
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length2);
        lr.m6820(arrayList3, sb, "\n", null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor);
        return sb.toString();
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static String m4850(String str) {
        int i2 = 4;
        return ed2.m5115(new os2(new ia(str, i2), new y20("    ", i2)), "\n");
    }
}
