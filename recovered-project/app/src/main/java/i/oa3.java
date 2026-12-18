package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class oa3 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f10644 = Pattern.compile("^\\s*(?:(\\d+)\\s*:\\s*)?(\\d{2})\\s*:\\s*(\\d{2})\\s*\\.\\s*(\\d{3})\\s*-->\\s*(?:(\\d+)\\s*:\\s*)?(\\d{2})\\s*:\\s*(\\d{2})\\s*\\.\\s*(\\d{3})\\s*.*$");

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m7647(Matcher matcher, int i2) {
        String group = matcher.group(i2);
        long m8526 = group != null ? qe3.m8526(-1L, group) : 0L;
        long m85262 = qe3.m8526(-1L, matcher.group(i2 + 1));
        long m85263 = qe3.m8526(-1L, matcher.group(i2 + 2));
        long m85264 = qe3.m8526(-1L, matcher.group(i2 + 3));
        if (m8526 < 0 || m85262 < 0 || m85263 < 0 || m85264 < 0 || m85262 > 59 || m85263 > 59) {
            return -1L;
        }
        return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m85264;
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        String[] split;
        int length;
        String str;
        int i2;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        for (String str2 : m8530.split("\n{2,}")) {
            zj2.m10392();
            String trim = str2.trim();
            String upperCase = trim.toUpperCase(Locale.US);
            if (!trim.isEmpty() && !upperCase.startsWith("WEBVTT") && !upperCase.startsWith("NOTE") && (length = (split = trim.split("\r?\n")).length) >= 1) {
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        str = null;
                        i2 = 0;
                        break;
                    }
                    if (split[i3].contains("-->")) {
                        str = split[i3];
                        i2 = i3 + 1;
                        break;
                    }
                    i3++;
                }
                if (str != null && i2 < length) {
                    Matcher matcher = f10644.matcher(str);
                    if (matcher.find()) {
                        long m7647 = m7647(matcher, 1);
                        long m76472 = m7647(matcher, 5);
                        if (qe3.m8503(m7647, m76472)) {
                            StringBuilder sb = new StringBuilder();
                            while (i2 < length) {
                                String trim2 = qe3.m8483(split[i2].replaceAll("<[^>]+>", "")).trim();
                                if (!trim2.isEmpty()) {
                                    if (sb.length() > 0) {
                                        sb.append('\n');
                                    }
                                    sb.append(trim2);
                                }
                                i2++;
                            }
                            String trim3 = sb.toString().trim();
                            if (!trim3.isEmpty()) {
                                arrayList.add(new cj0(m7647, m76472, Collections.singletonList(new ry(zj2.m10391(trim3), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // i.zj2
    /* renamed from: ۦۖۡ */
    public final void mo3978() {
    }
}
