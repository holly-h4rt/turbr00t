package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eh2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f5049 = Pattern.compile("^\\s*Format\\s*:\\s*(.*)$", 2);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f5050 = Pattern.compile("^\\s*Dialogue\\s*:\\s*(.*)$", 2);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Pattern f5052 = Pattern.compile("^\\s*(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})(?:\\s*[.:]\\s*(\\d+))?\\s*$");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Pattern f5051 = Pattern.compile("\\{\\s*[^}]*\\s*\\}");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String[] f5048 = {"layer", "start", "end", "style", "name", "marginl", "marginr", "marginv", "effect", "text"};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m5148(String str) {
        long j;
        Matcher matcher = f5052.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        long m8526 = qe3.m8526(-1L, matcher.group(1));
        long m85262 = qe3.m8526(-1L, matcher.group(2));
        long m85263 = qe3.m8526(-1L, matcher.group(3));
        String group = matcher.group(4);
        if (group == null || group.isEmpty()) {
            j = 0;
        } else {
            String trim = group.trim();
            if (trim.length() > 2) {
                trim = trim.substring(0, 2);
            }
            while (trim.length() < 2) {
                trim = trim.concat("0");
            }
            j = qe3.m8526(-1L, trim);
        }
        if (m8526 < 0 || m85262 < 0 || m85263 < 0 || j < 0 || m85262 > 59 || m85263 > 59) {
            return -1L;
        }
        return (j * 10) + (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m5149(String str) {
        return f5051.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ").trim();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        dh2 dh2Var;
        String m5149;
        String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
        ArrayList arrayList = new ArrayList();
        String[] strArr = f5048;
        ArrayList arrayList2 = new ArrayList(strArr.length);
        Collections.addAll(arrayList2, strArr);
        boolean z = false;
        for (String str : m8530.split("\r?\n")) {
            zj2.m10392();
            String trim = str.trim();
            if (!trim.isEmpty()) {
                if (!trim.startsWith("[") && !trim.startsWith(";")) {
                    Matcher matcher = f5049.matcher(trim);
                    if (matcher.matches()) {
                        String[] split = matcher.group(1).split(",");
                        ArrayList arrayList3 = new ArrayList(split.length);
                        for (String str2 : split) {
                            String replaceAll = str2.trim().toLowerCase(Locale.US).replaceAll("\\s+", "");
                            if (!replaceAll.isEmpty()) {
                                arrayList3.add(replaceAll);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            arrayList2 = arrayList3;
                        }
                    } else {
                        Matcher matcher2 = f5050.matcher(trim);
                        if (matcher2.matches()) {
                            String group = matcher2.group(1);
                            int indexOf = arrayList2.indexOf("start");
                            int indexOf2 = arrayList2.indexOf("end");
                            int indexOf3 = arrayList2.indexOf("text");
                            if (indexOf >= 0 && indexOf2 >= 0 && indexOf3 >= 0) {
                                String[] split2 = group.split(",", arrayList2.size());
                                if (split2.length > Math.max(indexOf3, Math.max(indexOf, indexOf2))) {
                                    long m5148 = m5148(split2[indexOf]);
                                    long m51482 = m5148(split2[indexOf2]);
                                    if (m5148 >= 0 && m51482 >= 0) {
                                        dh2Var = new dh2(m5148, split2[indexOf3], m51482);
                                        if (dh2Var != null && dh2Var.f4470 > dh2Var.f4471) {
                                            m5149 = m5149(dh2Var.f4472);
                                            if (!m5149.isEmpty()) {
                                                arrayList.add(new cj0(dh2Var.f4471, dh2Var.f4470, Collections.singletonList(new ry(zj2.m10391(m5149), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                                            }
                                        }
                                    }
                                }
                            }
                            dh2Var = null;
                            if (dh2Var != null) {
                                m5149 = m5149(dh2Var.f4472);
                                if (!m5149.isEmpty()) {
                                }
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (arrayList.isEmpty() && !z) {
            String m51492 = m5149(m8530);
            if (!m51492.isEmpty()) {
                arrayList.add(new cj0(0L, 2147483647L, Collections.singletonList(new ry(zj2.m10391(m51492), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return arrayList;
    }

    @Override // i.zj2
    /* renamed from: ۦۖۡ */
    public final void mo3978() {
    }
}
