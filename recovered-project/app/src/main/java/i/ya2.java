package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ya2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f16676 = Pattern.compile("<\\s*SYNC[^>]+Start\\s*=\\s*[\"']?(\\d+)[\"']?[^>]*>(.*?)(?=<\\s*(?:SYNC|/BODY|/SAMI)|\\z)", 34);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f16677 = Pattern.compile("<\\s*br\\s*/?>", 2);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Pattern f16678 = Pattern.compile("<[^>]+>");

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        long j;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f16676.matcher(m8530);
        long j2 = -1;
        String str = null;
        while (matcher.find()) {
            long m8526 = qe3.m8526(-1L, matcher.group(1));
            if (m8526 >= 0) {
                String trim = qe3.m8483(f16678.matcher(f16677.matcher(matcher.group(2).trim()).replaceAll("\n")).replaceAll("")).trim();
                if (str == null || str.isEmpty() || !qe3.m8503(j2, m8526)) {
                    j = m8526;
                } else {
                    j = m8526;
                    arrayList.add(new cj0(j2, j, Collections.singletonList(new ry(str, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                }
                str = trim.isEmpty() ? null : zj2.m10391(trim);
                j2 = j;
            }
        }
        if (str != null && !str.isEmpty()) {
            arrayList.add(new cj0(j2, 2147483647L, Collections.singletonList(new ry(str, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
        }
        return arrayList;
    }
}
