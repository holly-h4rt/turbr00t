package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zm1 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f17422 = Pattern.compile("^\\s*\\[\\s*(\\d+)\\s*]\\s*\\[\\s*(\\d*)\\s*]\\s*(.*)$");

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String group;
        char charAt;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        for (String str : m8530.split("\r?\n")) {
            Matcher matcher = f17422.matcher(str.trim());
            if (matcher.matches()) {
                long m8526 = qe3.m8526(-1L, matcher.group(1)) * 100;
                String trim = matcher.group(2).trim();
                long m85262 = trim.isEmpty() ? -1L : qe3.m8526(-1L, trim) * 100;
                if (m8526 >= 0 && ((m85262 < 0 || m85262 > m8526) && (group = matcher.group(3)) != null && !group.isEmpty())) {
                    String[] split = group.split("\\|", -1);
                    StringBuilder sb = new StringBuilder(group.length());
                    for (int i2 = 0; i2 < split.length; i2++) {
                        String str2 = split[i2];
                        if (i2 == 0 && str2.startsWith(" ")) {
                            str2 = str2.substring(1);
                        }
                        int i3 = 0;
                        while (i3 < str2.length() && ((charAt = str2.charAt(i3)) == '/' || charAt == '\\' || charAt == '_')) {
                            i3++;
                        }
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(str2.substring(i3).replace("\r", "").replace("\n", ""));
                    }
                    String trim2 = sb.toString().trim();
                    if (!zj2.m10391(trim2).isEmpty()) {
                        arrayList.add(new ym1(m8526, trim2, m85262));
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ym1 ym1Var = (ym1) arrayList.get(i4);
            long j = ym1Var.f16889;
            if (j < 0) {
                int i5 = i4 + 1;
                j = i5 < arrayList.size() ? ((ym1) arrayList.get(i5)).f16890 : 2147483647L;
            }
            long j2 = j;
            if (qe3.m8503(ym1Var.f16890, j2)) {
                arrayList2.add(new cj0(ym1Var.f16890, j2, Collections.singletonList(new ry(zj2.m10391(ym1Var.f16891), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return arrayList2;
    }
}
