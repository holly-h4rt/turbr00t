package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sj2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f13504 = Pattern.compile("^\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*[.,]\\s*(\\d+)\\s*,\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*[.,]\\s*(\\d+)\\s*$");

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m9160(Matcher matcher, int i2) {
        long j;
        long j2;
        long m8526 = qe3.m8526(-1L, matcher.group(i2));
        long m85262 = qe3.m8526(-1L, matcher.group(i2 + 1));
        long m85263 = qe3.m8526(-1L, matcher.group(i2 + 2));
        String group = matcher.group(i2 + 3);
        if (group != null && !group.isEmpty() && group.length() <= 3) {
            j = qe3.m8526(-1L, group);
            if (j >= 0) {
                if (group.length() != 1) {
                    j2 = group.length() == 2 ? 10L : 100L;
                    if (m8526 < 0 || m85262 < 0 || m85263 < 0 || j < 0 || m85262 > 59 || m85263 > 59) {
                        return -1L;
                    }
                    return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + j;
                }
                j *= j2;
                return m8526 < 0 ? -1L : -1L;
            }
        }
        j = -1;
        if (m8526 < 0) {
        }
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String[] strArr;
        int i2;
        String[] strArr2;
        int i3;
        CharSequence charSequence;
        char c = 0;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        String[] split = m8530.split("\n{2,}");
        int length = split.length;
        int i4 = 0;
        while (i4 < length) {
            String[] split2 = split[i4].trim().split("\r?\n");
            int length2 = split2.length;
            if (length2 >= 2) {
                Matcher matcher = f13504.matcher(split2[c].trim());
                if (matcher.find()) {
                    int i5 = 1;
                    long m9160 = m9160(matcher, 1);
                    CharSequence charSequence2 = "\n";
                    long m91602 = m9160(matcher, 5);
                    if (qe3.m8503(m9160, m91602)) {
                        StringBuilder sb = new StringBuilder();
                        while (i5 < length2) {
                            String trim = split2[i5].trim();
                            if (trim.isEmpty()) {
                                strArr2 = split;
                                i3 = length;
                                charSequence = charSequence2;
                            } else {
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                strArr2 = split;
                                charSequence = charSequence2;
                                i3 = length;
                                sb.append(trim.replace("[br]", charSequence).replace('|', '\n'));
                            }
                            i5++;
                            charSequence2 = charSequence;
                            split = strArr2;
                            length = i3;
                        }
                        strArr = split;
                        i2 = length;
                        if (sb.length() != 0) {
                            arrayList.add(new cj0(m9160, m91602, Collections.singletonList(new ry(zj2.m10391(sb.toString()), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                        }
                        i4++;
                        split = strArr;
                        length = i2;
                        c = 0;
                    }
                }
            }
            strArr = split;
            i2 = length;
            i4++;
            split = strArr;
            length = i2;
            c = 0;
        }
        if (arrayList.isEmpty()) {
            String m10391 = zj2.m10391(m8530.replace("[br]", "\n").replace('|', '\n'));
            if (!m10391.isEmpty()) {
                arrayList.add(new cj0(0L, 2147483647L, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return arrayList;
    }
}
