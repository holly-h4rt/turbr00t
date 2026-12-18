package org.jsoup.internal;

import i.f30;
import i.si1;
import i.te0;
import i.up;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import org.jsoup.helper.Validate;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class StringUtil {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String[] f18487 = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Pattern f18486 = Pattern.compile("^/(?>(?>\\.\\.?/)+)");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Pattern f18488 = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Pattern f18485 = Pattern.compile("[\\x00-\\x1f]*");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final SoftPool f18484 = new SoftPool(new up(7));

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class StringJoiner {

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public final String f18489;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public StringBuilder f18490 = StringUtil.borrowBuilder();

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public boolean f18491 = true;

        public StringJoiner(String str) {
            this.f18489 = str;
        }

        public StringJoiner add(Object obj) {
            Validate.notNull(this.f18490);
            if (!this.f18491) {
                this.f18490.append(this.f18489);
            }
            this.f18490.append(obj);
            this.f18491 = false;
            return this;
        }

        public StringJoiner append(Object obj) {
            Validate.notNull(this.f18490);
            this.f18490.append(obj);
            return this;
        }

        public String complete() {
            String releaseBuilder = StringUtil.releaseBuilder(this.f18490);
            this.f18490 = null;
            return releaseBuilder;
        }
    }

    public static void appendNormalisedWhitespace(StringBuilder sb, String str, boolean z) {
        int length = str.length();
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i2 < length) {
            int codePointAt = str.codePointAt(i2);
            if (isActuallyWhitespace(codePointAt)) {
                if ((!z || z2) && !z3) {
                    sb.append(' ');
                    z3 = true;
                }
            } else if (!isInvisibleChar(codePointAt)) {
                sb.appendCodePoint(codePointAt);
                z3 = false;
                z2 = true;
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    public static StringBuilder borrowBuilder() {
        return (StringBuilder) f18484.borrow();
    }

    public static String concat(char c, String str) {
        StringBuilder borrowBuilder = borrowBuilder();
        borrowBuilder.append(c);
        borrowBuilder.append(str);
        return releaseBuilder(borrowBuilder);
    }

    public static boolean hasHttpScheme(String str) {
        int indexOf = str.indexOf(58);
        return indexOf > 0 && isHttpScheme(str.substring(0, indexOf));
    }

    public static boolean in(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean inSorted(String str, String[] strArr) {
        if (strArr.length <= 8) {
            for (String str2 : strArr) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        } else if (Arrays.binarySearch(strArr, str) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean isActuallyWhitespace(int i2) {
        return i2 == 32 || i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 160;
    }

    public static boolean isAscii(String str) {
        Validate.notNull(str);
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) > 127) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAsciiLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    public static boolean isBlank(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!isWhitespace(str.codePointAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean isHexDigit(char c) {
        return isDigit(c) || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
    }

    public static boolean isHttpScheme(String str) {
        return str.equalsIgnoreCase("http") || str.equalsIgnoreCase("https");
    }

    public static boolean isInvisibleChar(int i2) {
        return i2 == 8203 || i2 == 173;
    }

    public static boolean isNumeric(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!isDigit(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isWhitespace(int i2) {
        return i2 == 32 || i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13;
    }

    public static String join(Collection<?> collection, String str) {
        return join(collection.iterator(), str);
    }

    public static String join(Iterator<?> it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String obj = it.next().toString();
        if (!it.hasNext()) {
            return obj;
        }
        StringJoiner stringJoiner = new StringJoiner(str);
        stringJoiner.add(obj);
        while (it.hasNext()) {
            stringJoiner.add(it.next());
        }
        return stringJoiner.complete();
    }

    public static String join(String[] strArr, String str) {
        return join(Arrays.asList(strArr), str);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.function.BinaryOperator] */
    public static Collector<CharSequence, ?, String> joining(final String str) {
        return Collector.of(new Supplier() { // from class: i.aj2
            @Override // java.util.function.Supplier
            public final Object get() {
                SoftPool softPool = StringUtil.f18484;
                return new StringUtil.StringJoiner(str);
            }
        }, new te0(4), new Object(), new si1(18), new Collector.Characteristics[0]);
    }

    public static String normaliseWhitespace(String str) {
        StringBuilder borrowBuilder = borrowBuilder();
        appendNormalisedWhitespace(borrowBuilder, str, false);
        return releaseBuilder(borrowBuilder);
    }

    public static String padding(int i2) {
        return padding(i2, 30);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [int, boolean] */
    public static String padding(int i2, int i3) {
        Validate.isTrue((~i2) >>> 31, "width must be >= 0");
        Validate.isTrue(i3 >= -1);
        if (i3 != -1) {
            i2 = Math.min(i2, i3);
        }
        if (i2 < 21) {
            return f18487[i2];
        }
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = ' ';
        }
        return String.valueOf(cArr);
    }

    public static String releaseBuilder(StringBuilder sb) {
        Validate.notNull(sb);
        String sb2 = sb.toString();
        releaseBuilderVoid(sb);
        return sb2;
    }

    public static void releaseBuilderVoid(StringBuilder sb) {
        if (sb.length() <= 8192) {
            sb.delete(0, sb.length());
            f18484.release(sb);
        }
    }

    public static String resolve(String str, String str2) {
        Pattern pattern = f18485;
        String str3 = "";
        String replaceAll = pattern.matcher(str).replaceAll("");
        String replaceAll2 = pattern.matcher(str2).replaceAll("");
        try {
            try {
                return resolve(new URL(replaceAll), replaceAll2).toExternalForm();
            } catch (MalformedURLException unused) {
                if (f18488.matcher(replaceAll2).find() && !hasHttpScheme(replaceAll2)) {
                    str3 = replaceAll2;
                }
                return str3;
            }
        } catch (MalformedURLException unused2) {
            URL url = new URL(replaceAll2);
            if (isHttpScheme(url.getProtocol()) && url.getHost().isEmpty()) {
                throw new MalformedURLException("Invalid URL: host is missing");
            }
            return url.toExternalForm();
        }
    }

    public static URL resolve(URL url, String str) {
        String replaceAll = f18485.matcher(str).replaceAll("");
        if (replaceAll.startsWith("?")) {
            replaceAll = url.getPath() + replaceAll;
        }
        URL url2 = new URL(url, replaceAll);
        String replaceFirst = f18486.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            StringBuilder m5294 = f30.m5294(replaceFirst, "#");
            m5294.append(url2.getRef());
            replaceFirst = m5294.toString();
        }
        URL url3 = new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), replaceFirst);
        if (isHttpScheme(url3.getProtocol()) && url3.getHost().isEmpty()) {
            throw new MalformedURLException("Invalid URL: host is missing");
        }
        return url3;
    }

    public static boolean startsWithNewline(String str) {
        return (str == null || str.length() == 0 || str.charAt(0) != '\n') ? false : true;
    }
}
