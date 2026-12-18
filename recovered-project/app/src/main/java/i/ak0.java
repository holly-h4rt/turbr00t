package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.net.Uri;
import android.text.TextUtils;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.ZipInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ak0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f2763;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f2764;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f2765;

    public ak0(String str, String str2, String str3) {
        this.f2764 = str;
        this.f2763 = str2;
        this.f2765 = str3 != null ? d43.m4251(str3, ".").trim() : null;
    }

    public /* synthetic */ ak0(String str, String str2, String str3, boolean z) {
        this.f2764 = str;
        this.f2763 = str2;
        this.f2765 = str3;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m3512(String str) {
        String str2;
        String str3;
        String m3514 = m3514(str);
        if (m3514 != null) {
            int length = str.length();
            for (int indexOf = str.indexOf("://") + 3; indexOf < str.length(); indexOf++) {
                char charAt = str.charAt(indexOf);
                if (charAt == '?' || charAt == '#') {
                    length = indexOf;
                    break;
                }
            }
            int indexOf2 = str.indexOf(47, str.indexOf("://") + 3);
            str2 = (indexOf2 < 0 || indexOf2 >= length) ? "" : str.substring(indexOf2, length);
        } else {
            str2 = str;
        }
        int length2 = str2.length();
        while (length2 > 0) {
            int i2 = length2 - 1;
            if (str2.charAt(i2) != '/') {
                break;
            }
            length2 = i2;
        }
        String substring = str2.substring(str2.lastIndexOf(47, length2 - 1) + 1, length2);
        if (m3514 != null) {
            try {
                str3 = URLDecoder.decode(substring.replace("+", "%2B"), "UTF-8");
            } catch (Exception unused) {
                str3 = null;
            }
            if (str3 != null) {
                substring = str3;
            }
        }
        if (substring.length() > 4 && substring.regionMatches(true, substring.length() - 4, ".txt", 0, 4)) {
            substring = f30.m5277(4, 0, substring);
        }
        String m3517 = m3517(substring);
        if (m3517 == null) {
            m3517 = m3517(m3514);
        }
        if (m3517 == null) {
            m3517 = m3517(str);
        }
        return m3517 != null ? m3517 : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[LOOP:0: B:7:0x0014->B:28:0x0096, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a A[EDGE_INSN: B:29:0x009a->B:30:0x009a BREAK  A[LOOP:0: B:7:0x0014->B:28:0x0096], SYNTHETIC] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3513(String str) {
        String str2;
        String substring;
        int length = str.length();
        int i2 = (length <= 0 || str.charAt(0) != 65279) ? 0 : 1;
        while (true) {
            str2 = null;
            if (i2 >= length) {
                break;
            }
            int i3 = i2;
            while (i3 < length && str.charAt(i3) != '\n' && str.charAt(i3) != '\r') {
                i3++;
            }
            String trim = str.substring(i2, i3).trim();
            if (!trim.startsWith("!")) {
                if (trim.length() > 1 && trim.charAt(0) == '#' && Character.isWhitespace(trim.charAt(1))) {
                    substring = trim.substring(2);
                }
                if (str2 == null) {
                    break;
                }
                i2 = i3 + 1;
            } else {
                substring = trim.substring(1);
            }
            String trim2 = substring.trim();
            if (trim2.regionMatches(true, 0, BookmarksWriter.TITLE, 0, 5)) {
                String trim3 = trim2.substring(5).trim();
                if (trim3.startsWith(":")) {
                    String trim4 = trim3.substring(1).trim();
                    if (!trim4.startsWith("%")) {
                        str2 = m3517(trim4);
                    }
                }
            }
            if (str2 == null) {
            }
        }
        return str2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static String m3514(String str) {
        String m3519 = m3519(str);
        if (m3519 == null) {
            return null;
        }
        String substring = m3519.substring(m3519.lastIndexOf(64) + 1);
        int lastIndexOf = substring.lastIndexOf(58);
        if (lastIndexOf >= 0 && substring.indexOf(93) < lastIndexOf) {
            substring = substring.substring(0, lastIndexOf);
        }
        if (substring.isEmpty()) {
            return null;
        }
        return substring.toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.zip.ZipInputStream, java.io.Closeable, java.io.InputStream] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m3515(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        ?? r1;
        String str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        r0 = null;
        FileInputStream fileInputStream2 = null;
        str2 = null;
        if (str != null && !str.isEmpty()) {
            try {
                lx0 lx0Var = new lx0(str);
                if (lx0Var.m7014()) {
                    fileInputStream = lx0Var.m7012();
                    try {
                        r1 = new ZipInputStream(fileInputStream);
                    } catch (Exception unused) {
                        r1 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        if (r1.getNextEntry() != null) {
                            InputStreamReader inputStreamReader = new InputStreamReader((InputStream) r1, StandardCharsets.UTF_8);
                            char[] cArr = new char[8192];
                            int i2 = 0;
                            while (i2 < 8192) {
                                int read = inputStreamReader.read(cArr, i2, 8192 - i2);
                                if (read == -1) {
                                    break;
                                }
                                i2 += read;
                            }
                            str2 = m3513(new String(cArr, 0, i2));
                        }
                        d43.m4387(r1);
                    } catch (Exception unused2) {
                        if (r1 != 0) {
                            fileInputStream = r1;
                        }
                        d43.m4387(fileInputStream);
                        return str2;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream2 = r1;
                        if (fileInputStream2 == null) {
                            fileInputStream2 = fileInputStream;
                        }
                        d43.m4387(fileInputStream2);
                        throw th;
                    }
                } else {
                    HashMap hashMap = d43.O;
                }
            } catch (Exception unused3) {
                fileInputStream = null;
                r1 = 0;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114 A[SYNTHETIC] */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ak0 m3516(String str, String str2) {
        int indexOf;
        String substring;
        String str3;
        String str4;
        if (str.length() > 8192) {
            return null;
        }
        if ((!str.regionMatches(true, 0, "abp:", 0, 4) && !str.regionMatches(true, 0, "ubo:", 0, 4) && !"subscribe.adblockplus.org".equals(m3514(str))) || (indexOf = str.indexOf(63)) < 0) {
            return null;
        }
        int indexOf2 = str.indexOf(35, indexOf);
        int i2 = indexOf + 1;
        if (indexOf2 < 0) {
            indexOf2 = str.length();
        }
        String[] split = str.substring(i2, indexOf2).replace("&amp;", "&").split("&");
        int length = split.length;
        boolean z = false;
        String str5 = null;
        String str6 = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            String str7 = split[i3];
            int indexOf3 = str7.indexOf(61);
            if (indexOf3 < 0) {
                substring = "";
            } else {
                String substring2 = str7.substring(0, indexOf3);
                substring = str7.substring(indexOf3 + 1);
                str7 = substring2;
            }
            if (str5 == null && str7.equals("location")) {
                try {
                    str4 = URLDecoder.decode(substring, "UTF-8");
                } catch (Exception unused) {
                    str4 = null;
                }
                if (str4 != null) {
                    String trim = str4.trim();
                    if (trim.indexOf(92) < 0) {
                        String m3519 = m3519(trim);
                        if (trim.length() <= 2048 && m3519 != null && m3519.indexOf(64) < 0 && m3519.indexOf(37) < 0 && m3514(trim) != null) {
                            StringBuilder sb = new StringBuilder(trim.length() + 8);
                            for (int i4 = 0; i4 < trim.length(); i4++) {
                                char charAt = trim.charAt(i4);
                                if (charAt == ' ') {
                                    sb.append("%20");
                                } else {
                                    int type = Character.getType(charAt);
                                    if (type != 15 && type != 16 && !Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                                        sb.append(charAt);
                                    }
                                }
                            }
                            str5 = sb.toString();
                            if (str5 != null) {
                                return null;
                            }
                        }
                    }
                }
                str5 = null;
                if (str5 != null) {
                }
            } else if (!z2 && str7.equals(BookmarksWriter.TITLE)) {
                try {
                    str3 = URLDecoder.decode(substring, "UTF-8");
                } catch (Exception unused2) {
                    str3 = null;
                }
                str6 = m3517(str3);
                z2 = true;
            }
        }
        if (str5 != null) {
            return new ak0(str5, str6, m3514(str2), z);
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m3517(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(Math.min(str.length(), 100));
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i2 < str.length() && i3 < 100) {
            int codePointAt = str.codePointAt(i2);
            i2 += Character.charCount(codePointAt);
            if (Character.isWhitespace(codePointAt) || Character.isSpaceChar(codePointAt)) {
                z = sb.length() > 0;
            } else {
                int type = Character.getType(codePointAt);
                if (type != 15 && type != 16 && type != 19 && type != 0) {
                    if (z) {
                        if (i3 + 2 > 100) {
                            break;
                        }
                        sb.append(' ');
                        i3++;
                        z = false;
                    }
                    sb.appendCodePoint(codePointAt);
                    i3++;
                }
            }
        }
        if (sb.length() != 0) {
            return sb.toString();
        }
        return null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ak0 m3518(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String scheme = Uri.parse(str).getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    String m4516 = d43.m4516(str);
                    if (!TextUtils.isEmpty(m4516)) {
                        return new ak0(d43.m4356(str), m4516, d43.m4221(m4516), false);
                    }
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m3519(String str) {
        int i2;
        char charAt;
        if (str == null) {
            return null;
        }
        if (str.regionMatches(true, 0, "https://", 0, 8)) {
            i2 = 8;
        } else {
            if (!str.regionMatches(true, 0, "http://", 0, 7)) {
                return null;
            }
            i2 = 7;
        }
        int i3 = i2;
        while (i3 < str.length() && (charAt = str.charAt(i3)) != '/' && charAt != '?' && charAt != '#' && charAt != '\\') {
            i3++;
        }
        return str.substring(i2, i3);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String m3520() {
        return this.f2764;
    }
}
