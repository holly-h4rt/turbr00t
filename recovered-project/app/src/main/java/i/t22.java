package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t22 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f13771 = Pattern.compile("<\\s*time\\b([^>]*)>", 2);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f13772 = Pattern.compile("\\b(begin|end|duration)\\s*=\\s*(?:[\"']([^\"']*)[\"']|([^\\s>]+))", 2);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Pattern f13774 = Pattern.compile("<\\s*br\\s*/?>", 2);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Pattern f13773 = Pattern.compile("<[^>]+>");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m9224(String str) {
        String str2;
        long j;
        long j2;
        if (str == null) {
            return -1L;
        }
        String[] split = str.trim().split(":");
        int length = split.length;
        if (length == 3) {
            j = qe3.m8526(-1L, split[0]);
            j2 = qe3.m8526(-1L, split[1]);
            str2 = split[2];
        } else if (length == 2) {
            j2 = qe3.m8526(-1L, split[0]);
            str2 = split[1];
            j = 0;
        } else {
            if (length != 1) {
                return -1L;
            }
            str2 = split[0];
            j = 0;
            j2 = 0;
        }
        String[] split2 = str2.split("\\.", 2);
        long m8526 = qe3.m8526(-1L, split2[0]);
        long m85262 = split2.length > 1 ? qe3.m8526(-1L, split2[1]) : 0L;
        if (j < 0 || j2 < 0 || m8526 < 0 || m85262 < 0 || j2 > 59 || m8526 > 59) {
            return -1L;
        }
        return (m85262 * 10) + (m8526 * 1000) + (j2 * 60000) + (j * 3600000);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m9225(String str, String str2) {
        Matcher matcher = f13772.matcher(str);
        while (matcher.find()) {
            if (str2.equalsIgnoreCase(matcher.group(1))) {
                return matcher.group(matcher.group(2) == null ? 3 : 2);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x003b, code lost:
    
        if (r3 <= 0) goto L6;
     */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        long j;
        Pattern pattern;
        Pattern pattern2;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f13771.matcher(m8530);
        Matcher matcher2 = Pattern.compile("<\\s*window\\b([^>]*)>", 2).matcher(m8530);
        int i2 = 1;
        long j2 = 0;
        if (matcher2.find()) {
            j = m9224(m9225(matcher2.group(1), "duration"));
        }
        j = 60000;
        int i3 = -1;
        long j3 = -1;
        long j4 = -1;
        while (true) {
            boolean find = matcher.find();
            long j5 = j2;
            pattern = f13774;
            pattern2 = f13773;
            if (!find) {
                break;
            }
            String group = matcher.group(i2);
            String m9225 = m9225(group, "begin");
            long m9224 = m9225 != null ? m9224(m9225) : j5;
            if (m9224 < j5) {
                i3 = -1;
            } else {
                if (i3 >= 0) {
                    String trim = qe3.m8483(pattern2.matcher(pattern.matcher(m8530.substring(i3, matcher.start())).replaceAll("\n")).replaceAll("")).trim();
                    if (!trim.isEmpty()) {
                        if (j3 <= j4) {
                            j3 = m9224;
                        }
                        if (qe3.m8503(j4, j3)) {
                            arrayList.add(new cj0(j4, j3, Collections.singletonList(new ry(zj2.m10391(trim), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                        }
                    }
                }
                String m92252 = m9225(group, "end");
                j3 = m92252 != null ? m9224(m92252) : -1L;
                i3 = matcher.end();
                j4 = m9224;
            }
            i2 = 1;
            j2 = j5;
        }
        if (i3 >= 0) {
            String trim2 = qe3.m8483(pattern2.matcher(pattern.matcher(m8530.substring(i3)).replaceAll("\n")).replaceAll("")).trim();
            if (!trim2.isEmpty()) {
                if (j3 <= j4) {
                    j3 = j4 + j;
                }
                if (qe3.m8503(j4, j3)) {
                    arrayList.add(new cj0(j4, j3, Collections.singletonList(new ry(zj2.m10391(trim2), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                }
            }
        }
        return arrayList;
    }
}
