package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x11 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final x11 f16020 = new x11();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ed1 f16021 = new ed1(12);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9867(String str) {
        String[] strArr;
        ed1 ed1Var = this.f16021;
        if (str != null) {
            int i2 = 0;
            while (true) {
                Pattern[] patternArr = (Pattern[]) ed1Var.f4996;
                if (i2 >= patternArr.length) {
                    break;
                }
                Matcher matcher = patternArr[i2].matcher(str);
                if (matcher.matches()) {
                    int groupCount = matcher.groupCount();
                    strArr = new String[groupCount];
                    int i3 = 0;
                    while (i3 < groupCount) {
                        int i4 = i3 + 1;
                        strArr[i3] = matcher.group(i4);
                        i3 = i4;
                    }
                } else {
                    i2++;
                }
            }
        } else {
            ed1Var.getClass();
        }
        strArr = null;
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str2 == null || str2.length() == 0) {
                return false;
            }
            try {
                if (Integer.parseInt(str2) > 255) {
                    return false;
                }
                if (str2.length() > 1 && str2.startsWith("0")) {
                    return false;
                }
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9868(String str) {
        return m9867(str) || m9869(str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m9869(String str) {
        boolean contains = str.contains("::");
        if (contains && str.indexOf("::") != str.lastIndexOf("::")) {
            return false;
        }
        if (str.startsWith(":") && !str.startsWith("::")) {
            return false;
        }
        if (str.endsWith(":") && !str.endsWith("::")) {
            return false;
        }
        String[] split = str.split(":");
        if (contains) {
            ArrayList arrayList = new ArrayList(Arrays.asList(split));
            if (str.endsWith("::")) {
                arrayList.add("");
            } else if (str.startsWith("::") && !arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            split = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        int length = split.length;
        if (length > 8) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            String str2 = split[i4];
            if (str2.length() == 0) {
                i3++;
                if (i3 > 1) {
                    return false;
                }
            } else if (i4 == length - 1 && str2.contains(".")) {
                if (!m9867(str2)) {
                    return false;
                }
                i2 += 2;
                i3 = 0;
            } else {
                if (str2.length() > 4) {
                    return false;
                }
                try {
                    int parseInt = Integer.parseInt(str2, 16);
                    if (parseInt < 0 || parseInt > 65535) {
                        return false;
                    }
                    i3 = 0;
                } catch (NumberFormatException unused) {
                    return false;
                }
            }
            i2++;
        }
        if (i2 <= 8) {
            return i2 >= 8 || contains;
        }
        return false;
    }
}
