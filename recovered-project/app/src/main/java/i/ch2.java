package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ch2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f3723 = Pattern.compile("^\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*[,.]\\s*(\\d{1,3})\\s*-->\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*[,.]\\s*(\\d{1,3}).*$");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f3724 = Pattern.compile("^\\s*(?:(\\d+)\\s*:)?(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*[,.]\\s*(\\d{1,3})\\s*$");

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Pattern f3726 = Pattern.compile("^\\s*((?:(?:\\d+\\s*:)?\\d{1,2}\\s*:\\s*\\d{1,2}\\s*[,.]\\s*\\d{1,3}))\\s*,\\s*((?:(?:\\d+\\s*:)?\\d{1,2}\\s*:\\s*\\d{1,2}\\s*[,.]\\s*\\d{1,3}))\\s*$");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Pattern f3725 = Pattern.compile("\\[(?:(\\d+)\\s*:)?(\\d{1,2})\\s*:\\s*(\\d{1,2})(?:[.:](\\d{1,3}))?]");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static long m3973(Matcher matcher, int i2) {
        long m8526 = qe3.m8526(-1L, matcher.group(i2));
        long m85262 = qe3.m8526(-1L, matcher.group(i2 + 1));
        long m85263 = qe3.m8526(-1L, matcher.group(i2 + 2));
        long m3976 = m3976(matcher.group(i2 + 3));
        if (m8526 < 0 || m85262 < 0 || m85263 < 0 || m3976 < 0 || m85262 > 59 || m85263 > 59) {
            return -1L;
        }
        return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m3976;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m3974(String str) {
        Matcher matcher = f3724.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        long m8526 = matcher.group(1) != null ? qe3.m8526(-1L, matcher.group(1)) : 0L;
        long m85262 = qe3.m8526(-1L, matcher.group(2));
        long m85263 = qe3.m8526(-1L, matcher.group(3));
        long m3976 = m3976(matcher.group(4));
        if (m8526 < 0 || m85262 < 0 || m85263 < 0 || m3976 < 0 || m85262 > 59 || m85263 > 59) {
            return -1L;
        }
        return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m3976;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static cj0 m3975(long j, String str, long j2) {
        return new cj0(j, j2, Collections.singletonList(new ry(zj2.m10391(str), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE)));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static long m3976(String str) {
        long j;
        String trim = str.trim();
        if (trim.isEmpty()) {
            return -1L;
        }
        if (trim.length() > 3) {
            trim = trim.substring(0, 3);
        }
        long m8526 = qe3.m8526(-1L, trim);
        if (m8526 < 0) {
            return -1L;
        }
        if (trim.length() == 1) {
            j = 100;
        } else {
            if (trim.length() != 2) {
                return m8526;
            }
            j = 10;
        }
        return m8526 * j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        r17 = r5;
     */
    @Override // i.zj2
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        int i2;
        String str;
        String str2;
        String[] strArr;
        int i3;
        String str3;
        int i4;
        int i5;
        String str4;
        int i6;
        String[] strArr2;
        int i7;
        int length = bArr.length;
        int i8 = 0;
        String trim = zj2.m10391(qe3.m8484(bArr, 0, length)).trim();
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, length));
        ArrayList arrayList = new ArrayList();
        String[] split = m8530.split("\r?\n");
        int i9 = 0;
        while (true) {
            int length2 = split.length;
            i2 = 1;
            str = "";
            if (i9 >= length2) {
                break;
            }
            zj2.m10392();
            String trim2 = split[i9].trim();
            Pattern pattern = f3723;
            Matcher matcher = pattern.matcher(trim2);
            if (matcher.matches()) {
                long m3973 = m3973(matcher, 1);
                i5 = i8;
                str4 = trim;
                long m39732 = m3973(matcher, 5);
                if (qe3.m8503(m3973, m39732)) {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        i6 = i9 + 1;
                        if (i6 >= length2) {
                            break;
                        }
                        String trim3 = split[i6].trim();
                        if (trim3.isEmpty()) {
                            i6 = i9 + 2;
                            break;
                        }
                        if (pattern.matcher(trim3).matches()) {
                            break;
                        }
                        strArr2 = split;
                        if (trim3.matches("^-?\\d+\\s*$") && (i7 = i9 + 2) < length2 && pattern.matcher(strArr2[i7].trim()).matches()) {
                            break;
                        }
                        String trim4 = trim3.replaceAll("<[^>]+>", "").trim();
                        if (!trim4.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(trim4);
                        }
                        i9 = i6;
                        split = strArr2;
                    }
                    String trim5 = sb.toString().trim();
                    if (!trim5.isEmpty()) {
                        arrayList.add(m3975(m3973, trim5, m39732));
                    }
                    i9 = i6;
                    i8 = i5;
                    trim = str4;
                    split = strArr2;
                } else {
                    i9++;
                }
            } else {
                i9++;
                i5 = i8;
                str4 = trim;
            }
            strArr2 = split;
            i8 = i5;
            trim = str4;
            split = strArr2;
        }
        int i10 = i8;
        String str5 = trim;
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            String[] split2 = m8530.split("\n{2,}");
            int length3 = split2.length;
            int i11 = i10;
            while (i11 < length3) {
                String str6 = split2[i11];
                zj2.m10392();
                String[] split3 = str6.trim().split("\r?\n");
                int length4 = split3.length;
                if (length4 >= 2) {
                    Matcher matcher2 = f3726.matcher(split3[i10].trim());
                    if (matcher2.matches()) {
                        long m3974 = m3974(matcher2.group(i2));
                        str3 = str;
                        long m39742 = m3974(matcher2.group(2));
                        if (qe3.m8503(m3974, m39742)) {
                            StringBuilder sb2 = new StringBuilder();
                            int i12 = 1;
                            while (true) {
                                strArr = split2;
                                if (i12 >= length4) {
                                    break;
                                }
                                String trim6 = split3[i12].replaceAll("<[^>]+>", str3).trim();
                                if (trim6.isEmpty()) {
                                    i4 = length3;
                                } else {
                                    if (sb2.length() > 0) {
                                        i4 = length3;
                                        sb2.append('\n');
                                    } else {
                                        i4 = length3;
                                    }
                                    sb2.append(trim6);
                                }
                                i12++;
                                split2 = strArr;
                                length3 = i4;
                            }
                            i3 = length3;
                            String trim7 = sb2.toString().trim();
                            if (!trim7.isEmpty()) {
                                arrayList.add(m3975(m3974, trim7, m39742));
                            }
                        } else {
                            strArr = split2;
                            i3 = length3;
                        }
                        i11++;
                        str = str3;
                        split2 = strArr;
                        length3 = i3;
                        i2 = 1;
                    }
                }
                strArr = split2;
                i3 = length3;
                str3 = str;
                i11++;
                str = str3;
                split2 = strArr;
                length3 = i3;
                i2 = 1;
            }
            str2 = str;
            if (arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                String[] split4 = m8530.split("\r?\n");
                int length5 = split4.length;
                for (int i13 = i10; i13 < length5; i13++) {
                    String str7 = split4[i13];
                    zj2.m10392();
                    Matcher matcher3 = f3725.matcher(str7);
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = -1;
                    while (matcher3.find()) {
                        long j = -1;
                        long m8526 = matcher3.group(1) != null ? qe3.m8526(-1L, matcher3.group(1)) : 0L;
                        long m85262 = qe3.m8526(-1L, matcher3.group(2));
                        long m85263 = qe3.m8526(-1L, matcher3.group(3));
                        long m3976 = matcher3.group(4) != null ? m3976(matcher3.group(4)) : 0L;
                        if (m8526 >= 0 && m85262 >= 0 && m85263 >= 0 && m3976 >= 0 && m85262 <= 59 && m85263 <= 59) {
                            j = (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m3976;
                        }
                        if (j >= 0) {
                            arrayList3.add(Long.valueOf(j));
                        }
                        i14 = matcher3.end();
                    }
                    if (!arrayList3.isEmpty() && i14 >= 0 && i14 <= str7.length()) {
                        String trim8 = str7.substring(i14).replaceAll("<[^>]+>", str2).trim();
                        if (!trim8.isEmpty()) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new bh2(((Long) it.next()).longValue(), trim8));
                            }
                        }
                    }
                }
                Collections.sort(arrayList2, new t42(3));
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                int i15 = i10;
                while (i15 < arrayList2.size()) {
                    zj2.m10392();
                    bh2 bh2Var = (bh2) arrayList2.get(i15);
                    i15++;
                    long j2 = i15 < arrayList2.size() ? ((bh2) arrayList2.get(i15)).f3269 : 2147483647L;
                    long j3 = bh2Var.f3269;
                    if (j2 > j3) {
                        arrayList4.add(m3975(j3, bh2Var.f3268, j2));
                    }
                }
                arrayList = arrayList4;
            }
        } else {
            str2 = "";
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        String trim9 = qe3.m8530(str5).replaceAll("<[^>]+>", str2).trim();
        return trim9.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(trim9, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
    }

    @Override // i.zj2
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo3978() {
    }
}
