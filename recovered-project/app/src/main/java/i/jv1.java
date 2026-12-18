package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jv1 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f8025 = Pattern.compile("^\\s*(\\d+)\\s*,\\s*(\\d+)\\s*,\\s*(?:\"([^\"]*)\"?|(.+))$");

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        for (String str : m8530.split("\r?\n")) {
            Matcher matcher = f8025.matcher(str);
            if (matcher.matches()) {
                long m8526 = qe3.m8526(-1L, matcher.group(1));
                long m85262 = qe3.m8526(-1L, matcher.group(2));
                if (m8526 >= 0 && m85262 > m8526) {
                    String group = matcher.group(matcher.group(3) == null ? 4 : 3);
                    if (group == null) {
                        group = "";
                    }
                    String m10391 = zj2.m10391(group.replace('|', '\n'));
                    if (!m10391.isEmpty()) {
                        arrayList.add(new cj0(m8526 * 100, m85262 * 100, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        String m103912 = zj2.m10391(m8530.replace('|', '\n'));
        return m103912.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(m103912, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
    }
}
