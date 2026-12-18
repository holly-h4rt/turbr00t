package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h43 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f6457 = Pattern.compile("^\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})(?:\\.(\\d{1,2}))?(?:(?:\\s*[:=]\\s*)|\\s+)(.*)$");

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String[] strArr;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        String[] split = m8530.split("\r?\n");
        int length = split.length;
        int i2 = 0;
        while (i2 < length) {
            Matcher matcher = f6457.matcher(split[i2]);
            if (matcher.matches()) {
                long j = -1;
                long m8526 = qe3.m8526(-1L, matcher.group(1));
                long m85262 = qe3.m8526(-1L, matcher.group(2));
                long m85263 = qe3.m8526(-1L, matcher.group(3));
                strArr = split;
                long m85264 = matcher.group(4) != null ? qe3.m8526(0L, matcher.group(4)) : 0L;
                if (m8526 >= 0 && m85262 >= 0 && m85263 >= 0 && m85262 <= 59 && m85263 <= 59 && m85264 <= 99) {
                    j = (m85264 * 10) + (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000);
                }
                String m10391 = zj2.m10391(matcher.group(5).replace('|', '\n'));
                if (j >= 0 && !m10391.isEmpty()) {
                    arrayList.add(new g43(j, m10391));
                }
            } else {
                strArr = split;
            }
            i2++;
            split = strArr;
        }
        if (arrayList.isEmpty()) {
            String m103912 = zj2.m10391(m8530.replace('|', '\n'));
            return m103912.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(m103912, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i3 = 0;
        while (i3 < arrayList.size()) {
            g43 g43Var = (g43) arrayList.get(i3);
            i3++;
            long j2 = i3 < arrayList.size() ? ((g43) arrayList.get(i3)).f5943 : 2147483647L;
            long j3 = g43Var.f5943;
            if (j2 > j3) {
                arrayList2.add(new cj0(j3, j2, Collections.singletonList(new ry(g43Var.f5942, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return arrayList2;
    }
}
