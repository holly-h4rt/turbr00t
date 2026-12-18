package acr.browser.lightning.utils;

import i.aa1;
import i.b23;
import i.b61;
import i.g61;
import i.jk;
import i.jw0;
import i.m51;
import i.q51;
import i.zw1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class TranslateHtmlProtocol {
    static final char ANCHOR = '1';
    static final String API_KEY = "AIzaSyATBXajvzQLTDHEQbcpq0Ihe0vWDHmO520";
    static final String CONTENT_TYPE = "application/json+protobuf";
    static final char FIXED = '2';
    static final char FREE = '0';
    static final String URL = "https://translate-pa.googleapis.com/v1/translateHtml";
    private static final Pattern MARKER = Pattern.compile("<a i=(\\d{1,5})>(.*?)</a>", 32);
    private static final Pattern BREAK = Pattern.compile("(?i)<br\\s*/?>");
    private static final Pattern MARKUP = Pattern.compile("<[^>]*>");
    private static final Pattern ENTITY = Pattern.compile("&(#[0-9]{1,7}|#[xX][0-9a-fA-F]{1,6}|[a-zA-Z]{2,8});");
    private static final String NO_BREAK_SPACE = String.valueOf((char) 160);

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Reply {
        final List<String> languages;
        final List<String> translations;

        public Reply(List<String> list, List<String> list2) {
            this.translations = list;
            this.languages = list2;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Segment {
        final String html;
        final int id;
        final String mask;

        public Segment(int i2, String str, String str2) {
            this.id = i2;
            this.html = str;
            this.mask = str2;
        }
    }

    private TranslateHtmlProtocol() {
    }

    private static void appendToNearestRun(String str, List<Integer> list, StringBuilder[] sbArr, int i2, String str2) {
        int length = sbArr.length;
        for (int min = Math.min(i2, length - 1); min >= 0; min--) {
            if (kind(str, list.get(min).intValue()) != '2') {
                StringBuilder sb = sbArr[min];
                sb.append(' ');
                sb.append(str2);
                return;
            }
        }
        for (int max = Math.max(i2 + 1, 0); max < length; max++) {
            if (kind(str, list.get(max).intValue()) != '2') {
                sbArr[max].insert(0, str2 + ' ');
                return;
            }
        }
    }

    public static String applyData(List<Segment> list, Reply reply) {
        m51 m51Var = new m51();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Segment segment = list.get(i2);
            m51 m51Var2 = new m51();
            for (String str : unitTexts(reply.translations.get(i2), segment.mask)) {
                m51Var2.m7160(str);
            }
            m51 m51Var3 = new m51();
            m51Var3.f9405.add(new g61(Integer.valueOf(segment.id)));
            m51Var3.m7162(m51Var2);
            m51Var.m7162(m51Var3);
        }
        return m51Var.toString();
    }

    public static List<List<Segment>> batches(List<Segment> list, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        for (Segment segment : list) {
            if (!arrayList2.isEmpty() && (segment.html.length() + i4 > i2 || arrayList2.size() >= i3)) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
                i4 = 0;
            }
            arrayList2.add(segment);
            i4 += segment.html.length();
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public static int chars(List<Segment> list) {
        Iterator<Segment> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().html.length();
        }
        return i2;
    }

    public static String clean(String str) {
        return decodeEntities(MARKUP.matcher(BREAK.matcher(str).replaceAll("\n")).replaceAll("")).trim();
    }

    public static String decodeEntities(String str) {
        if (str.indexOf(38) < 0) {
            return str;
        }
        Matcher matcher = ENTITY.matcher(str);
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        while (matcher.find()) {
            String decodeEntity = decodeEntity(matcher.group(1));
            if (decodeEntity != null) {
                sb.append((CharSequence) str, i2, matcher.start());
                sb.append(decodeEntity);
                i2 = matcher.end();
            }
        }
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (r5.equals("gt") == false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String decodeEntity(String str) {
        char c = 0;
        if (str.charAt(0) != '#') {
            switch (str.hashCode()) {
                case 3309:
                    break;
                case 3464:
                    if (str.equals("lt")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 96708:
                    if (str.equals("amp")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3000915:
                    if (str.equals("apos")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3374865:
                    if (str.equals("nbsp")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3482377:
                    if (str.equals("quot")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return ">";
                case 1:
                    return "<";
                case 2:
                    return "&";
                case 3:
                    return "'";
                case 4:
                    return NO_BREAK_SPACE;
                case 5:
                    return "\"";
            }
        }
        try {
            int parseInt = (str.charAt(1) == 'x' || str.charAt(1) == 'X') ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str.substring(1));
            if (parseInt > 0 && Character.isValidCodePoint(parseInt)) {
                return new String(Character.toChars(parseInt));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static int firstWritable(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) != '2') {
                return i2;
            }
        }
        return -1;
    }

    private static boolean inOrder(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            if (intValue < i2) {
                return false;
            }
            i2 = intValue;
        }
        return i2 >= 0 && !list.contains(-1);
    }

    private static boolean isMask(String str) {
        if (str.isEmpty()) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '0' && charAt != '1' && charAt != '2') {
                return false;
            }
        }
        return true;
    }

    private static char kind(String str, int i2) {
        return i2 >= 0 ? str.charAt(i2) : FREE;
    }

    private static int lastWritableUnit(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != '2') {
                return length;
            }
        }
        return -1;
    }

    public static String mainLanguage(List<Segment> list, List<String> list2) {
        HashMap hashMap = new HashMap();
        String str = null;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size() && i3 < list2.size(); i3++) {
            String str2 = list2.get(i3);
            if (str2 != null && !str2.isEmpty() && !str2.equals("und")) {
                Integer num = (Integer) hashMap.get(str2);
                int length = list.get(i3).html.length() + (num != null ? num.intValue() : 0);
                hashMap.put(str2, Integer.valueOf(length));
                if (length > i2) {
                    str = str2;
                    i2 = length;
                }
            }
        }
        return str;
    }

    private static int nearestWritable(String str, int i2) {
        for (int min = Math.min(i2, str.length() - 1); min >= 0; min--) {
            if (str.charAt(min) != '2') {
                return min;
            }
        }
        for (int max = Math.max(i2 + 1, 0); max < str.length(); max++) {
            if (str.charAt(max) != '2') {
                return max;
            }
        }
        return -1;
    }

    public static List<Segment> parseCollect(String str, int i2) {
        q51 m3635 = b23.m3635(str);
        ArrayList arrayList = null;
        if (m3635 instanceof b61) {
            aa1 aa1Var = ((b61) m3635).f3009;
            if (((q51) aa1Var.get("t")).mo5486() == i2) {
                m51 m51Var = (m51) aa1Var.get("s");
                arrayList = new ArrayList(m51Var.f9405.size());
                Iterator it = m51Var.f9405.iterator();
                while (it.hasNext()) {
                    m51 m8346 = ((q51) it.next()).m8346();
                    String mo5487 = m8346.m7161(1).mo5487();
                    String mo54872 = m8346.m7161(2).mo5487();
                    if (!mo5487.isEmpty() && isMask(mo54872)) {
                        arrayList.add(new Segment(m8346.m7161(0).mo5486(), mo5487, mo54872));
                    }
                }
            } else {
                jk.m6318("collect result for another request");
            }
        } else {
            jw0.m6364(m3635, "Not a JSON Object: ");
        }
        return arrayList;
    }

    public static String parseCollectChunk(String str, int i2) {
        String str2;
        if (str.length() <= (i2 * 6) + 2) {
            q51 m3635 = b23.m3635(str);
            if ((m3635 instanceof g61) && (((g61) m3635).f5966 instanceof String)) {
                String mo5487 = m3635.mo5487();
                if (mo5487.length() <= i2) {
                    return mo5487;
                }
                str2 = "collect chunk too long";
            } else {
                str2 = "collect chunk is not a string";
            }
        } else {
            str2 = "collect chunk envelope too long";
        }
        jk.m6318(str2);
        return null;
    }

    private static int parseIndex(String str, int i2) {
        int parseInt;
        try {
            parseInt = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        if (parseInt >= i2) {
            return -1;
        }
        return parseInt;
    }

    public static Reply parseReply(String str, int i2) {
        m51 m8346 = b23.m3635(str).m8346();
        ArrayList arrayList = m8346.m7161(0).m8346().f9405;
        if (arrayList.size() != i2) {
            StringBuilder m10439 = zw1.m10439(i2, "expected ", " translations, got ");
            m10439.append(arrayList.size());
            throw new IllegalStateException(m10439.toString());
        }
        ArrayList arrayList2 = new ArrayList(i2);
        Iterator it = arrayList.iterator();
        while (true) {
            String str2 = "";
            if (!it.hasNext()) {
                break;
            }
            q51 q51Var = (q51) it.next();
            q51Var.getClass();
            if (q51Var instanceof g61) {
                str2 = q51Var.mo5487();
            }
            arrayList2.add(str2);
        }
        ArrayList arrayList3 = new ArrayList(i2);
        if (m8346.f9405.size() > 1) {
            q51 m7161 = m8346.m7161(1);
            m7161.getClass();
            if (m7161 instanceof m51) {
                Iterator it2 = m8346.m7161(1).m8346().f9405.iterator();
                while (it2.hasNext()) {
                    q51 q51Var2 = (q51) it2.next();
                    q51Var2.getClass();
                    arrayList3.add(q51Var2 instanceof g61 ? q51Var2.mo5487() : "");
                }
            }
        }
        return new Reply(arrayList2, arrayList3);
    }

    private static void placeInOrder(String str, List<Integer> list, List<String> list2, List<String> list3, StringBuilder[] sbArr) {
        StringBuilder sb;
        int length = str.length();
        int size = list2.size();
        boolean[] zArr = new boolean[length];
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            zArr[it.next().intValue()] = true;
        }
        int i2 = 0;
        String str2 = null;
        while (i2 <= size) {
            String str3 = list3.get(i2);
            if (!clean(str3).isEmpty()) {
                int i3 = -1;
                int intValue = i2 > 0 ? list.get(i2 - 1).intValue() : -1;
                int intValue2 = i2 < size ? list.get(i2).intValue() : length;
                for (int i4 = intValue + 1; i4 < intValue2 && i3 < 0; i4++) {
                    if (!zArr[i4] && str.charAt(i4) != '2') {
                        i3 = i4;
                    }
                }
                if (i3 >= 0) {
                    sb = sbArr[i3];
                } else {
                    char charAt = intValue >= 0 ? str.charAt(intValue) : '2';
                    char charAt2 = intValue2 < length ? str.charAt(intValue2) : '2';
                    if (charAt == '0' || (charAt == '1' && charAt2 != '0')) {
                        sb = sbArr[intValue];
                    } else if (charAt2 != '2') {
                        str2 = str3;
                    } else {
                        int nearestWritable = nearestWritable(str, intValue);
                        if (nearestWritable >= 0) {
                            sb = sbArr[nearestWritable];
                            sb.append(' ');
                        }
                    }
                }
                sb.append(str3);
            }
            if (i2 < size) {
                int intValue3 = list.get(i2).intValue();
                if (str2 != null) {
                    sbArr[intValue3].append(str2);
                    str2 = null;
                }
                sbArr[intValue3].append(list2.get(i2));
            }
            i2++;
        }
    }

    private static void placeReordered(String str, List<Integer> list, List<String> list2, List<String> list3, StringBuilder[] sbArr) {
        int lastWritableUnit;
        int size = list2.size();
        StringBuilder[] sbArr2 = new StringBuilder[size];
        for (int i2 = 0; i2 < size; i2++) {
            sbArr2[i2] = new StringBuilder(list2.get(i2));
        }
        int i3 = 0;
        while (true) {
            if (i3 > size) {
                break;
            }
            String str2 = list3.get(i3);
            if (!clean(str2).isEmpty()) {
                int i4 = i3 - 1;
                int i5 = i3 < size ? i3 : -1;
                char kind = i4 >= 0 ? kind(str, list.get(i4).intValue()) : '2';
                char kind2 = i5 >= 0 ? kind(str, list.get(i5).intValue()) : '2';
                if (kind == '0' || (kind == '1' && kind2 != '0')) {
                    sbArr2[i4].append(str2);
                } else if (kind2 != '2') {
                    sbArr2[i5].insert(0, str2);
                } else {
                    appendToNearestRun(str, list, sbArr2, i4, str2);
                }
            }
            i3++;
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < str.length(); i6++) {
            if (str.charAt(i6) == '0') {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            if (kind(str, list.get(i8).intValue()) != '0') {
                lastWritableUnit = list.get(i8).intValue();
            } else if (arrayList.isEmpty()) {
                lastWritableUnit = lastWritableUnit(str);
            } else {
                lastWritableUnit = ((Integer) arrayList.get(Math.min(i7, arrayList.size() - 1))).intValue();
                i7++;
            }
            if (lastWritableUnit >= 0) {
                if (sbArr[lastWritableUnit].length() > 0) {
                    sbArr[lastWritableUnit].append(' ');
                }
                sbArr[lastWritableUnit].append((CharSequence) sbArr2[i8]);
            }
        }
    }

    public static String requestBody(List<Segment> list, String str) {
        m51 m51Var = new m51();
        Iterator<Segment> it = list.iterator();
        while (it.hasNext()) {
            m51Var.m7160(it.next().html);
        }
        m51 m51Var2 = new m51();
        m51Var2.m7162(m51Var);
        m51Var2.m7160("auto");
        m51Var2.m7160(str);
        m51 m51Var3 = new m51();
        m51Var3.m7162(m51Var2);
        m51Var3.m7160("te");
        return m51Var3.toString();
    }

    public static String[] unitTexts(String str, String str2) {
        int length = str2.length();
        String[] strArr = new String[length];
        Arrays.fill(strArr, "");
        if (length != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Matcher matcher = MARKER.matcher(str);
            int i2 = 0;
            while (matcher.find()) {
                arrayList3.add(str.substring(i2, matcher.start()));
                arrayList.add(Integer.valueOf(parseIndex(matcher.group(1), length)));
                arrayList2.add(matcher.group(2));
                i2 = matcher.end();
            }
            arrayList3.add(str.substring(i2));
            if (arrayList2.isEmpty()) {
                int firstWritable = firstWritable(str2);
                if (firstWritable >= 0) {
                    strArr[firstWritable] = clean(str);
                }
            } else {
                StringBuilder[] sbArr = new StringBuilder[length];
                for (int i3 = 0; i3 < length; i3++) {
                    sbArr[i3] = new StringBuilder();
                }
                if (inOrder(arrayList)) {
                    placeInOrder(str2, arrayList, arrayList2, arrayList3, sbArr);
                } else {
                    placeReordered(str2, arrayList, arrayList2, arrayList3, sbArr);
                }
                for (int i4 = 0; i4 < length; i4++) {
                    strArr[i4] = str2.charAt(i4) == '2' ? "" : clean(sbArr[i4].toString());
                }
            }
        }
        return strArr;
    }
}
