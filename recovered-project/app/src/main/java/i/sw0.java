package i;

import java.util.ArrayList;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sw0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f13640;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ArrayList f13641;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public String f13642;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f13644;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f13643 = "";

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f13645 = "";

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f13638 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f13639 = mr.m7315("");

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static ArrayList m9191(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int m3990 = cj2.m3990(str, '&', i2, 4);
            if (m3990 == -1) {
                m3990 = str.length();
            }
            int m39902 = cj2.m3990(str, '=', i2, 4);
            if (m39902 == -1 || m39902 > m3990) {
                arrayList.add(str.substring(i2, m3990));
                str2 = null;
            } else {
                arrayList.add(str.substring(i2, m39902));
                str2 = str.substring(m39902 + 1, m3990);
            }
            arrayList.add(str2);
            i2 = m3990 + 1;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r1 != r3) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.f13644;
        if (str2 != null) {
            sb.append(str2);
            str = "://";
        } else {
            str = "//";
        }
        sb.append(str);
        if (this.f13643.length() > 0 || this.f13645.length() > 0) {
            sb.append(this.f13643);
            if (this.f13645.length() > 0) {
                sb.append(':');
                sb.append(this.f13645);
            }
            sb.append('@');
        }
        String str3 = this.f13640;
        if (str3 != null) {
            if (cj2.m3991(str3, ':')) {
                sb.append('[');
                sb.append(this.f13640);
                sb.append(']');
            } else {
                sb.append(this.f13640);
            }
        }
        int i2 = -1;
        if (this.f13638 != -1 || this.f13644 != null) {
            int m9193 = m9193();
            String str4 = this.f13644;
            if (str4 != null) {
                if (str4.equals("http")) {
                    i2 = 80;
                } else if (str4.equals("https")) {
                    i2 = 443;
                }
            }
            sb.append(':');
            sb.append(m9193);
        }
        ArrayList arrayList = this.f13639;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append((String) arrayList.get(i3));
        }
        if (this.f13641 != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f13641;
            arrayList2.getClass();
            bu0.m3842(arrayList2, sb);
        }
        if (this.f13642 != null) {
            sb.append('#');
            sb.append(this.f13642);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r2 != false) goto L37;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9192(int i2, int i3, String str) {
        if (i2 != i3) {
            char charAt = str.charAt(i2);
            ArrayList arrayList = this.f13639;
            if (charAt == '/' || charAt == '\\') {
                arrayList.clear();
                arrayList.add("");
                i2++;
            } else {
                arrayList.set(arrayList.size() - 1, "");
            }
            while (i2 < i3) {
                int m9314 = te3.m9314(i2, i3, str, "/\\");
                boolean z = m9314 < i3;
                String m5034 = e10.m5034(str, i2, m9314, " \"<>^`{}|/\\?#", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                if (!m5034.equals(".") && !m5034.equalsIgnoreCase("%2e")) {
                    if (m5034.equals("..") || m5034.equalsIgnoreCase("%2e.") || m5034.equalsIgnoreCase(".%2e") || m5034.equalsIgnoreCase("%2e%2e")) {
                        if (((String) arrayList.remove(arrayList.size() - 1)).length() == 0 && !arrayList.isEmpty()) {
                            arrayList.set(arrayList.size() - 1, "");
                        }
                        arrayList.add("");
                    } else if (((CharSequence) vs1.m9742(1, arrayList)).length() == 0) {
                        arrayList.set(arrayList.size() - 1, m5034);
                    } else {
                        arrayList.add(m5034);
                    }
                }
                if (z) {
                    m9314++;
                }
                i2 = m9314;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m9193() {
        int i2 = this.f13638;
        if (i2 != -1) {
            return i2;
        }
        String str = this.f13644;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final tw0 m9194() {
        String str;
        ArrayList arrayList;
        String str2 = this.f13644;
        if (str2 != null) {
            String m5041 = e10.m5041(0, 0, 7, this.f13643);
            String m50412 = e10.m5041(0, 0, 7, this.f13645);
            String str3 = this.f13640;
            if (str3 != null) {
                int m9193 = m9193();
                ArrayList arrayList2 = this.f13639;
                ArrayList arrayList3 = new ArrayList(nr.m7566(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(e10.m5041(0, 0, 7, (String) it.next()));
                }
                ArrayList<String> arrayList4 = this.f13641;
                if (arrayList4 != null) {
                    arrayList = new ArrayList(nr.m7566(arrayList4, 10));
                    for (String str4 : arrayList4) {
                        arrayList.add(str4 != null ? e10.m5041(0, 0, 3, str4) : null);
                    }
                } else {
                    arrayList = null;
                }
                String str5 = this.f13642;
                return new tw0(str2, m5041, m50412, str3, m9193, arrayList3, arrayList, str5 != null ? e10.m5041(0, 0, 7, str5) : null, toString());
            }
            str = "host == null";
        } else {
            str = "scheme == null";
        }
        jk.m6318(str);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01d8, code lost:
    
        if (r6 < 65536) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r13 == ':') goto L32;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9195(tw0 tw0Var, String str) {
        int i2;
        char c;
        int i3;
        int m9314;
        String substring;
        String str2;
        int i4;
        char charAt;
        str.getClass();
        byte[] bArr = te3.f14049;
        int i5 = 0;
        int m9317 = te3.m9317(0, str.length(), str);
        int m9318 = te3.m9318(m9317, str.length(), str);
        char c2 = 65535;
        if (m9318 - m9317 >= 2) {
            char charAt2 = str.charAt(m9317);
            if ((y21.m10004(charAt2, 97) >= 0 && y21.m10004(charAt2, R.styleable.AppCompatTheme_windowFixedWidthMajor) <= 0) || (y21.m10004(charAt2, 65) >= 0 && y21.m10004(charAt2, 90) <= 0)) {
                i2 = m9317 + 1;
                while (true) {
                    if (i2 >= m9318) {
                        break;
                    }
                    char charAt3 = str.charAt(i2);
                    if (('a' <= charAt3 && charAt3 < '{') || (('A' <= charAt3 && charAt3 < '[') || (('0' <= charAt3 && charAt3 < ':') || charAt3 == '+' || charAt3 == '-' || charAt3 == '.'))) {
                        i2++;
                    }
                }
            }
        }
        i2 = -1;
        int i6 = 1;
        if (i2 != -1) {
            if (jj2.m6309(str, m9317, "https:", true)) {
                this.f13644 = "https";
                m9317 += 6;
            } else {
                if (!jj2.m6309(str, m9317, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i2) + '\'');
                }
                this.f13644 = "http";
                m9317 += 5;
            }
        } else {
            if (tw0Var == null) {
                jk.m6316("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? cj2.m3996(6, str).concat("...") : str));
                return;
            }
            this.f13644 = tw0Var.f14283;
        }
        int i7 = m9317;
        int i8 = 0;
        while (true) {
            c = '/';
            i3 = i6;
            if (i7 >= m9318 || !((charAt = str.charAt(i7)) == '/' || charAt == '\\')) {
                break;
            }
            i8++;
            i7++;
            i6 = i3;
        }
        char c3 = '#';
        if (i8 >= 2 || tw0Var == null || !y21.m9980(tw0Var.f14283, this.f13644)) {
            int i9 = m9317 + i8;
            int i10 = 0;
            while (true) {
                m9314 = te3.m9314(i9, m9318, str, "@/\\?#");
                char charAt4 = m9314 != m9318 ? str.charAt(m9314) : c2;
                if (charAt4 == c2 || charAt4 == c3 || charAt4 == c || charAt4 == '\\' || charAt4 == '?') {
                    break;
                }
                if (charAt4 == '@') {
                    if (i5 == 0) {
                        int m9315 = te3.m9315(str, ':', i9, m9314);
                        String m5034 = e10.m5034(str, i9, m9315, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                        if (i10 != 0) {
                            m5034 = zw1.m10438(new StringBuilder(), this.f13643, "%40", m5034);
                        }
                        this.f13643 = m5034;
                        if (m9315 != m9314) {
                            this.f13645 = e10.m5034(str, m9315 + 1, m9314, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                            i5 = i3;
                        }
                        i10 = i3;
                    } else {
                        this.f13645 += "%40" + e10.m5034(str, i9, m9314, " \"':;<=>@[]^`{}|/\\?#", R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                    }
                    i9 = m9314 + 1;
                }
                c3 = '#';
                c = '/';
                c2 = 65535;
            }
            int i11 = i9;
            while (true) {
                if (i11 < m9314) {
                    char charAt5 = str.charAt(i11);
                    if (charAt5 == ':') {
                        break;
                    }
                    if (charAt5 != '[') {
                        i11++;
                    }
                    do {
                        i11++;
                        if (i11 < m9314) {
                        }
                        i11++;
                    } while (str.charAt(i11) != ']');
                    i11++;
                } else {
                    i11 = m9314;
                    break;
                }
            }
            int i12 = i11 + 1;
            if (i12 < m9314) {
                this.f13640 = re3.m8830(e10.m5041(i9, i11, 4, str));
                try {
                    i4 = Integer.parseInt(e10.m5034(str, i12, m9314, "", R.styleable.AppCompatTheme_windowFixedHeightMajor));
                    if (i3 <= i4) {
                    }
                } catch (NumberFormatException unused) {
                }
                i4 = -1;
                this.f13638 = i4;
                if (i4 == -1) {
                    substring = str.substring(i12, m9314);
                    str2 = "Invalid URL port: \"";
                    jw0.m6369(substring, str2);
                    return;
                }
            } else {
                this.f13640 = re3.m8830(e10.m5041(i9, i11, 4, str));
                String str3 = this.f13644;
                str3.getClass();
                this.f13638 = str3.equals("http") ? 80 : str3.equals("https") ? 443 : -1;
            }
            if (this.f13640 == null) {
                substring = str.substring(i9, i11);
                str2 = "Invalid URL host: \"";
                jw0.m6369(substring, str2);
                return;
            }
            m9317 = m9314;
        } else {
            this.f13643 = tw0Var.m9392();
            this.f13645 = tw0Var.m9400();
            this.f13640 = tw0Var.f14279;
            this.f13638 = tw0Var.f14277;
            ArrayList arrayList = this.f13639;
            arrayList.clear();
            arrayList.addAll(tw0Var.m9401());
            if (m9317 == m9318 || str.charAt(m9317) == '#') {
                String m9394 = tw0Var.m9394();
                this.f13641 = m9394 != null ? m9191(e10.m5034(m9394, 0, 0, " \"'<>#", 83)) : null;
            }
        }
        int m93142 = te3.m9314(m9317, m9318, str, "?#");
        m9192(m9317, m93142, str);
        if (m93142 < m9318 && str.charAt(m93142) == '?') {
            int m93152 = te3.m9315(str, '#', m93142, m9318);
            this.f13641 = m9191(e10.m5034(str, m93142 + 1, m93152, " \"'<>#", 80));
            m93142 = m93152;
        }
        if (m93142 >= m9318 || str.charAt(m93142) != '#') {
            return;
        }
        this.f13642 = e10.m5034(str, m93142 + 1, m9318, "", 48);
    }
}
