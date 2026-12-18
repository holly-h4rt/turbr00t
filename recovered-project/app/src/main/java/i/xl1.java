package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xl1 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f16327 = Pattern.compile("^\\s*\\{\\s*(\\d+|DEFAULT)\\s*\\}\\s*\\{\\s*(\\d*)\\s*\\}\\s*(.*)$", 2);

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String[] strArr;
        int i2;
        double d;
        long j;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        String[] split = m8530.split("\r?\n");
        int length = split.length;
        double d2 = 23.976d;
        int i3 = 0;
        while (i3 < length) {
            Matcher matcher = f16327.matcher(split[i3].trim());
            if (!matcher.matches() || "DEFAULT".equalsIgnoreCase(matcher.group(1))) {
                strArr = split;
                i2 = length;
            } else {
                long m8526 = qe3.m8526(-1L, matcher.group(1));
                String trim = matcher.group(2).trim();
                if (trim.isEmpty()) {
                    i2 = length;
                    j = -1;
                } else {
                    long m85262 = qe3.m8526(-1L, trim);
                    i2 = length;
                    j = m85262;
                }
                String group = matcher.group(3);
                if (m8526 <= 1 && group != null) {
                    double m8531 = qe3.m8531(group, d2);
                    if (Double.isFinite(m8531) && m8531 > 3.0d && m8531 < 100.0d) {
                        strArr = split;
                        d2 = m8531;
                        i3++;
                        length = i2;
                        split = strArr;
                    }
                }
                if (m8526 < 0 || ((j >= 0 && j <= m8526) || group == null || group.isEmpty())) {
                    strArr = split;
                } else {
                    String[] split2 = group.split("\\|", -1);
                    StringBuilder sb = new StringBuilder(group.length());
                    int length2 = split2.length;
                    int i4 = 0;
                    while (i4 < length2) {
                        String[] strArr2 = split;
                        double d3 = d2;
                        String replaceAll = split2[i4].replaceAll("\\{[^}]+\\}", "");
                        if (replaceAll.startsWith("/")) {
                            replaceAll = replaceAll.substring(1);
                        }
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(replaceAll);
                        i4++;
                        split = strArr2;
                        d2 = d3;
                    }
                    strArr = split;
                    d = d2;
                    String trim2 = sb.toString().trim();
                    if (!trim2.isEmpty()) {
                        arrayList.add(new wl1((long) ((m8526 / d) * 1000.0d), trim2, j >= 0 ? (long) ((j / d) * 1000.0d) : -1L));
                    }
                    d2 = d;
                    i3++;
                    length = i2;
                    split = strArr;
                }
            }
            d = d2;
            d2 = d;
            i3++;
            length = i2;
            split = strArr;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            wl1 wl1Var = (wl1) arrayList.get(i5);
            long j2 = wl1Var.f15809;
            if (j2 < 0) {
                int i6 = i5 + 1;
                j2 = i6 < arrayList.size() ? ((wl1) arrayList.get(i6)).f15810 : 2147483647L;
            }
            long j3 = j2;
            if (qe3.m8503(wl1Var.f15810, j3)) {
                arrayList2.add(new cj0(wl1Var.f15810, j3, Collections.singletonList(new ry(zj2.m10391(wl1Var.f15811), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return arrayList2;
    }
}
