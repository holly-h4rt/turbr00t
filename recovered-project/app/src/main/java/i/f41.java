package i;

import acr.browser.lightning.view.Barcode;
import android.text.Layout;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f41 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f5386 = Pattern.compile("(\\d+)\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})(?:\\s*[.:]\\s*(\\d+))?");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final Pattern f5387 = Pattern.compile("@\\s*(\\d+)");

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final Pattern f5389 = Pattern.compile("^\\s*((?:@\\s*\\d+|\\d+\\s*:\\s*\\d{1,2}\\s*:\\s*\\d{1,2}(?:\\s*[.:]\\s*\\d+)?))\\s+((?:@\\s*\\d+|\\d+\\s*:\\s*\\d{1,2}\\s*:\\s*\\d{1,2}(?:\\s*[.:]\\s*\\d+)?))\\s+(.*)$");

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Pattern f5388 = Pattern.compile("^([a-zA-Z0-9:]+|\\[\\s*[a-zA-Z0-9_]+\\s*])+\\s*(.*)$");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Pattern f5385 = Pattern.compile("\\{\\s*[^}]*\\s*\\}");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m5300(int i2, String str) {
        if (i2 <= 0) {
            return -1L;
        }
        Matcher matcher = f5387.matcher(str);
        if (matcher.matches()) {
            long m8526 = qe3.m8526(-1L, matcher.group(1));
            if (m8526 >= 0) {
                return (m8526 * 1000) / i2;
            }
            return -1L;
        }
        Matcher matcher2 = f5386.matcher(str);
        if (!matcher2.matches()) {
            return -1L;
        }
        long m85262 = qe3.m8526(-1L, matcher2.group(1));
        long m85263 = qe3.m8526(-1L, matcher2.group(2));
        long m85264 = qe3.m8526(-1L, matcher2.group(3));
        long m85265 = matcher2.group(4) != null ? qe3.m8526(-1L, matcher2.group(4)) : 0L;
        if (m85262 < 0 || m85263 < 0 || m85264 < 0 || m85265 < 0 || m85263 > 59 || m85264 > 59) {
            return -1L;
        }
        return ((m85265 * 1000) / i2) + (m85264 * 1000) + (m85263 * 60000) + (m85262 * 3600000);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m5301(int i2, String str) {
        boolean z;
        long j = 0;
        if (str.isEmpty() || i2 <= 0) {
            return 0L;
        }
        if (str.startsWith("-")) {
            str = str.substring(1);
            z = true;
        } else {
            if (str.startsWith("+")) {
                str = str.substring(1);
            }
            z = false;
        }
        if (str.contains(":")) {
            j = m5300(i2, str);
        } else {
            try {
                if (str.contains(".")) {
                    String[] split = str.split("\\.");
                    long m8526 = split.length > 0 ? qe3.m8526(-1L, split[0]) : -1L;
                    long m85262 = split.length > 1 ? qe3.m8526(-1L, split[1]) : -1L;
                    if (m8526 >= 0 && m85262 >= 0) {
                        j = (m8526 * 1000) + ((m85262 * 1000) / i2);
                    }
                } else {
                    long m85263 = qe3.m8526(-1L, str);
                    if (m85263 >= 0) {
                        j = (m85263 * 1000) / i2;
                    }
                }
            } catch (RuntimeException unused) {
            }
        }
        return z ? -j : j;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03bf  */
    /* JADX WARN: Type inference failed for: r2v50, types: [i.e41, java.lang.Object] */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        int i2;
        String str;
        String str2;
        String str3;
        Matcher matcher;
        Matcher matcher2;
        String m5288;
        HashMap hashMap;
        char c;
        float f;
        float f2;
        Matcher matcher3;
        float f3;
        float f4;
        Matcher matcher4;
        int i3;
        int i4;
        float f5;
        float f6;
        int i5;
        int i6;
        float f7;
        float f8;
        int i7;
        float f9;
        Layout.Alignment alignment;
        String trim;
        StringBuilder sb;
        int i8;
        float f10;
        float f11;
        Layout.Alignment alignment2;
        long j;
        int i9 = 0;
        String[] split = qe3.m8530(qe3.m8484(bArr, 0, bArr.length)).split("\r?\n");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder(Barcode.UPC_E);
        for (String str4 : split) {
            String trim2 = str4.trim();
            if (trim2.endsWith("\\")) {
                sb2.append((CharSequence) trim2, 0, trim2.length() - 1);
            } else {
                int length = str4.length();
                int i10 = 0;
                while (i10 < length) {
                    int codePointAt = str4.codePointAt(i10);
                    if (!Character.isWhitespace(codePointAt)) {
                        break;
                    }
                    i10 += Character.charCount(codePointAt);
                }
                sb2.append(str4.substring(i10, length));
                arrayList.add(sb2.toString());
                sb2.setLength(0);
            }
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i11 = 30;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            i2 = i9;
            str = "]";
            if (!it.hasNext()) {
                break;
            }
            Iterator it2 = it;
            String str5 = (String) it.next();
            long j6 = j2;
            String trim3 = str5.trim();
            if (trim3.isEmpty()) {
                j = j4;
            } else if (trim3.startsWith("#")) {
                String trim4 = trim3.substring(1).trim();
                String[] split2 = trim4.split("\\s+", 2);
                String str6 = split2[i2];
                j = j4;
                Locale locale = Locale.ROOT;
                String upperCase = str6.toUpperCase(locale);
                String str7 = split2.length > 1 ? split2[1] : "";
                if (upperCase.startsWith("T") || upperCase.equals("TIMERES")) {
                    int m8532 = qe3.m8532(i11, str7);
                    if (m8532 > 0) {
                        i11 = m8532;
                    }
                } else if (upperCase.startsWith("S") || upperCase.equals("SHIFT")) {
                    j4 = m5301(i11, str7);
                    j2 = j6;
                    i9 = i2;
                    it = it2;
                } else if (upperCase.startsWith("R") || upperCase.equals("RAMP")) {
                    j2 = m5301(i11, str7);
                    j4 = j;
                    i9 = i2;
                    it = it2;
                } else if (upperCase.startsWith("Q") || upperCase.equals("QUANTIZE")) {
                    long m8526 = qe3.m8526(-1L, str7);
                    if (m8526 > 0) {
                        j5 = (m8526 * 1000) / i11;
                    }
                } else if (upperCase.startsWith(DataUsageInfo.DAY)) {
                    Matcher matcher5 = Pattern.compile("(?i)^D(?:IRECTIVE)?\\s*(\\d+)?\\s+([^\\]\\s]+)(?:\\s+(.+))?$").matcher(trim4);
                    if (matcher5.matches()) {
                        String group = matcher5.group(1) != null ? matcher5.group(1) : "0";
                        String upperCase2 = matcher5.group(2).toUpperCase(locale);
                        String group2 = matcher5.group(3);
                        hashMap2.put(DataUsageInfo.DAY + group, upperCase2);
                        if (group2 != null) {
                            hashMap2.put("[" + group2.trim().toUpperCase(locale) + "]", upperCase2);
                        }
                    }
                }
            } else {
                j = j4;
                Matcher matcher6 = f5389.matcher(str5);
                if (matcher6.matches()) {
                    long m5300 = m5300(i11, matcher6.group(1)) + j;
                    long m53002 = m5300(i11, matcher6.group(2)) + j;
                    if (m5300 < 0) {
                        m5300 = 0;
                    }
                    if (m53002 < 0) {
                        m53002 = 0;
                    }
                    if (m53002 > m5300) {
                        if (m53002 > j3) {
                            j3 = m53002;
                        }
                        String group3 = matcher6.group(3);
                        ?? obj = new Object();
                        obj.f4841 = m5300;
                        obj.f4840 = m53002;
                        obj.f4842 = group3;
                        arrayList2.add(obj);
                    }
                }
            }
            j2 = j6;
            j4 = j;
            i9 = i2;
            it = it2;
        }
        if (j2 != 0 && j3 != 0) {
            double d = (j3 + r21) / j3;
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                e41 e41Var = (e41) it3.next();
                e41Var.f4841 = (long) (e41Var.f4841 * d);
                e41Var.f4840 = (long) (e41Var.f4840 * d);
            }
        }
        if (j5 > 0) {
            int i12 = i2;
            while (i12 < arrayList2.size() - 1) {
                e41 e41Var2 = (e41) arrayList2.get(i12);
                i12++;
                long j7 = ((e41) arrayList2.get(i12)).f4841;
                long j8 = e41Var2.f4840;
                if (j7 > j8 && j7 - j8 < j5) {
                    e41Var2.f4840 = j7;
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        cj0 cj0Var = null;
        while (it4.hasNext()) {
            e41 e41Var3 = (e41) it4.next();
            String trim5 = e41Var3.f4842.trim();
            if (!trim5.isEmpty()) {
                int i13 = i2;
                if (Character.isLetter(trim5.charAt(i13)) || trim5.charAt(i13) == '[') {
                    Matcher matcher7 = f5388.matcher(trim5);
                    if (matcher7.matches()) {
                        str3 = matcher7.group(1).toUpperCase(Locale.ROOT);
                        str2 = matcher7.group(2);
                        matcher = Pattern.compile("\\[\\s*([a-zA-Z0-9_]+)\\s*\\]").matcher(str3);
                        StringBuffer stringBuffer = new StringBuffer();
                        while (matcher.find()) {
                            String str8 = "[" + matcher.group(1).toUpperCase(Locale.ROOT) + str;
                            if (hashMap2.containsKey(str8)) {
                                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) hashMap2.get(str8)));
                            }
                        }
                        matcher.appendTail(stringBuffer);
                        matcher2 = Pattern.compile("D\\s*(\\d*)").matcher(stringBuffer.toString());
                        StringBuffer stringBuffer2 = new StringBuffer();
                        while (matcher2.find()) {
                            String group4 = matcher2.group(0);
                            if (group4.equals(DataUsageInfo.DAY)) {
                                group4 = "D0";
                            }
                            if (hashMap2.containsKey(group4)) {
                                matcher2.appendReplacement(stringBuffer2, Matcher.quoteReplacement((String) hashMap2.get(group4)));
                            }
                        }
                        matcher2.appendTail(stringBuffer2);
                        String stringBuffer3 = stringBuffer2.toString();
                        boolean contains = stringBuffer3.contains("VA");
                        boolean contains2 = stringBuffer3.contains("VU");
                        m5288 = f30.m5288(" ", stringBuffer3, " ");
                        if (!m5288.contains(" VT") || m5288.contains("VT")) {
                            hashMap = hashMap2;
                            c = 3;
                        } else if (m5288.contains(" VM") || m5288.contains("VM")) {
                            hashMap = hashMap2;
                            c = 2;
                        } else {
                            hashMap = hashMap2;
                            c = 1;
                        }
                        char c2 = (!m5288.contains(" JL") || m5288.contains("JL")) ? (char) 4 : (m5288.contains(" JR") || m5288.contains("JR")) ? (char) 6 : (char) 5;
                        String str9 = str;
                        Iterator it5 = it4;
                        if (Pattern.compile("HL\\s*(-?\\d+)").matcher(m5288).find()) {
                            f = 100.0f;
                            f2 = -1.0f;
                        } else {
                            f = 100.0f;
                            f2 = Math.max(0, qe3.m8532(0, r2.group(1))) / 100.0f;
                        }
                        matcher3 = Pattern.compile("HR\\s*(\\d+)").matcher(m5288);
                        if (matcher3.find()) {
                            f3 = f2;
                            f4 = -1.0f;
                        } else {
                            f3 = f2;
                            float m85322 = qe3.m8532(100, matcher3.group(1));
                            float f12 = f;
                            f4 = Math.min(f12, m85322) / f12;
                        }
                        matcher4 = Pattern.compile("VL\\s*(-?\\d+)").matcher(m5288);
                        if (matcher4.find()) {
                            i3 = 1;
                            if (c == 3) {
                                f6 = 0.0f;
                                i6 = 0;
                                i5 = 0;
                            } else {
                                if (c == 2) {
                                    i4 = 1;
                                    f5 = 0.5f;
                                } else {
                                    i4 = 2;
                                    f5 = 0.9f;
                                }
                                f6 = f5;
                                i5 = i4;
                                i6 = 0;
                            }
                        } else {
                            i3 = 1;
                            f6 = qe3.m8532(0, matcher4.group(1));
                            i6 = 1;
                            i5 = Integer.MIN_VALUE;
                        }
                        if (f3 == -1.0f) {
                            f7 = f3;
                        } else if (f4 != -1.0f) {
                            f7 = 0.01f;
                        } else {
                            if (c2 == 4) {
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                f9 = 0.1f;
                                f8 = -3.4028235E38f;
                                i7 = 0;
                            } else if (c2 == 6) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                f9 = 0.9f;
                                f8 = -3.4028235E38f;
                                i7 = 2;
                            } else {
                                alignment2 = Layout.Alignment.ALIGN_CENTER;
                                f10 = 0.5f;
                                f11 = -3.4028235E38f;
                                alignment = alignment2;
                                f8 = f11;
                                i7 = i3;
                                f9 = f10;
                            }
                            trim = f5385.matcher(str2).replaceAll("").replace("\\n", "\n").replace("\\N", "\n").replace("\\~", " ").replace("~", " ").replace("\\D", "").replace("\\T", "").replaceAll("\\\\[IiBbUuNn]", "").replaceAll("\\\\[CF][0-9a-fA-F]", "").replace("\\{", "{").replace("\\\\", "\\").trim();
                            if (trim.isEmpty()) {
                                i8 = 0;
                            } else {
                                if ((contains || contains2) && cj0Var != null) {
                                    List list = cj0Var.f3745;
                                    if (cj0Var.f3744 == e41Var3.f4841 && cj0Var.f3743 == e41Var3.f4840 && !list.isEmpty()) {
                                        ry ryVar = (ry) list.get(0);
                                        CharSequence charSequence = ryVar.f13148;
                                        if (contains) {
                                            sb = new StringBuilder();
                                            sb.append(trim);
                                            sb.append("\n");
                                            sb.append((Object) charSequence);
                                        } else {
                                            sb = new StringBuilder();
                                            sb.append((Object) charSequence);
                                            sb.append("\n");
                                            sb.append(trim);
                                        }
                                        String sb3 = sb.toString();
                                        qy m8930 = ryVar.m8930();
                                        m8930.f12592 = zj2.m10391(sb3);
                                        m8930.f12591 = null;
                                        i8 = 0;
                                        list.set(0, m8930.m8742());
                                    }
                                }
                                i8 = 0;
                                cj0Var = new cj0(e41Var3.f4841, e41Var3.f4840, Collections.singletonList(new ry(zj2.m10391(trim), alignment, null, f6, i6, i5, f9, i7, Integer.MIN_VALUE, -3.4028235E38f, f8, -3.4028235E38f, -16777216, Integer.MIN_VALUE)));
                                arrayList3.add(cj0Var);
                            }
                            hashMap2 = hashMap;
                            i2 = i8;
                            str = str9;
                            it4 = it5;
                        }
                        if (f4 == -1.0f) {
                            f4 = 0.99f;
                        }
                        f11 = Math.max(0.1f, f4 - f7);
                        f10 = (f11 / 2.0f) + f7;
                        alignment2 = null;
                        alignment = alignment2;
                        f8 = f11;
                        i7 = i3;
                        f9 = f10;
                        trim = f5385.matcher(str2).replaceAll("").replace("\\n", "\n").replace("\\N", "\n").replace("\\~", " ").replace("~", " ").replace("\\D", "").replace("\\T", "").replaceAll("\\\\[IiBbUuNn]", "").replaceAll("\\\\[CF][0-9a-fA-F]", "").replace("\\{", "{").replace("\\\\", "\\").trim();
                        if (trim.isEmpty()) {
                        }
                        hashMap2 = hashMap;
                        i2 = i8;
                        str = str9;
                        it4 = it5;
                    }
                }
            }
            str2 = trim5;
            str3 = "";
            matcher = Pattern.compile("\\[\\s*([a-zA-Z0-9_]+)\\s*\\]").matcher(str3);
            StringBuffer stringBuffer4 = new StringBuffer();
            while (matcher.find()) {
            }
            matcher.appendTail(stringBuffer4);
            matcher2 = Pattern.compile("D\\s*(\\d*)").matcher(stringBuffer4.toString());
            StringBuffer stringBuffer22 = new StringBuffer();
            while (matcher2.find()) {
            }
            matcher2.appendTail(stringBuffer22);
            String stringBuffer32 = stringBuffer22.toString();
            boolean contains3 = stringBuffer32.contains("VA");
            boolean contains22 = stringBuffer32.contains("VU");
            m5288 = f30.m5288(" ", stringBuffer32, " ");
            if (m5288.contains(" VT")) {
            }
            hashMap = hashMap2;
            c = 3;
            if (m5288.contains(" JL")) {
            }
            String str92 = str;
            Iterator it52 = it4;
            if (Pattern.compile("HL\\s*(-?\\d+)").matcher(m5288).find()) {
            }
            matcher3 = Pattern.compile("HR\\s*(\\d+)").matcher(m5288);
            if (matcher3.find()) {
            }
            matcher4 = Pattern.compile("VL\\s*(-?\\d+)").matcher(m5288);
            if (matcher4.find()) {
            }
            if (f3 == -1.0f) {
            }
            if (f4 == -1.0f) {
            }
            f11 = Math.max(0.1f, f4 - f7);
            f10 = (f11 / 2.0f) + f7;
            alignment2 = null;
            alignment = alignment2;
            f8 = f11;
            i7 = i3;
            f9 = f10;
            trim = f5385.matcher(str2).replaceAll("").replace("\\n", "\n").replace("\\N", "\n").replace("\\~", " ").replace("~", " ").replace("\\D", "").replace("\\T", "").replaceAll("\\\\[IiBbUuNn]", "").replaceAll("\\\\[CF][0-9a-fA-F]", "").replace("\\{", "{").replace("\\\\", "\\").trim();
            if (trim.isEmpty()) {
            }
            hashMap2 = hashMap;
            i2 = i8;
            str = str92;
            it4 = it52;
        }
        return arrayList3;
    }
}
