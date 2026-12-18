package i;

import java.util.Arrays;
import java.util.HashMap;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class oy {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final HashMap f11398;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f11399;

    static {
        HashMap hashMap = new HashMap();
        f11399 = hashMap;
        HashMap hashMap2 = new HashMap();
        f11398 = hashMap2;
        String[] strArr = {"active", "checked", "default", "disabled", "empty", "enabled", "first-child", "first-of-type", "focus", "hover", "in-range", "indeterminate", "invalid", "last-child", "last-of-type", "link", "only-child", "only-of-type", "optional", "out-of-range", "read-only", "read-write", "required", "root", "scope", "target", "valid", "visited"};
        for (int i2 = 0; i2 < 28; i2++) {
            hashMap.put(strArr[i2], 37);
        }
        String[] strArr2 = {"after", "backdrop", "before", "first-letter", "first-line", "selection", "-webkit-resizer", "-webkit-scrollbar", "-webkit-scrollbar-button", "-webkit-scrollbar-corner", "-webkit-scrollbar-thumb", "-webkit-scrollbar-track", "-webkit-scrollbar-track-piece"};
        for (int i3 = 0; i3 < 13; i3++) {
            hashMap2.put(strArr2[i3], 37);
        }
        zw1.m10440(47, hashMap, "placeholder-shown", 54, "defined");
        zw1.m10440(60, hashMap, "focus-within", 65, "any-link");
        hashMap.put("fullscreen", 71);
        hashMap.put("focus-visible", 86);
        hashMap.put("modal", 105);
        Integer valueOf = Integer.valueOf(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
        hashMap.put("autofill", valueOf);
        hashMap.put("picture-in-picture", valueOf);
        hashMap.put("popover-open", Integer.valueOf(R.styleable.AppCompatTheme_tooltipForegroundColor));
        Integer valueOf2 = Integer.valueOf(R.styleable.AppCompatTheme_windowActionModeOverlay);
        hashMap.put("user-invalid", valueOf2);
        hashMap.put("user-valid", valueOf2);
        hashMap2.put("placeholder", 57);
        hashMap2.put("marker", 86);
        hashMap2.put("file-selector-button", 89);
    }

    public static boolean O(int i2, String str, String str2) {
        return str2.length() + i2 <= str.length() && m7994(i2, str2.length() + i2, str, str2);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean m7985(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean m7986(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r' || c == '\f';
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static boolean m7987(char c) {
        return m7992(c) || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r7 <= r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        if (r7 >= r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r11.charAt(r7) != ' ') goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (java.lang.Character.isValidCodePoint(r8) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
    
        r2.appendCodePoint(r8);
        r4 = r7 + 1;
     */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m7988(String str) {
        if (str == null || str.indexOf(92) == -1) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            int i3 = i2 + 1;
            int i4 = 0;
            int i5 = i3;
            while (charAt == '\\' && i5 < length && i5 - i2 <= 6) {
                char charAt2 = str.charAt(i5);
                if ((charAt2 < '0' || charAt2 > '9') && ((charAt2 < 'a' || charAt2 > 'f') && (charAt2 < 'A' || charAt2 > 'F'))) {
                    break;
                }
                i4 = (i4 << 4) + Character.digit(str.charAt(i5), 16);
                i5++;
            }
            sb.append(charAt);
            i2 = i3;
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static String m7989(int i2, String str, String str2) {
        int m8012;
        int m8005;
        int length = str2.length() + i2 + 1;
        int m8000 = m8000(length, str.length(), str);
        if (m8000 == -1 || m8012 >= (m8005 = m8005((m8012 = m8012(length + 1, m8000, str)), m8000, str))) {
            return null;
        }
        return str.substring(m8012, m8005);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean m7990(String str, String str2) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt == '\'' || charAt == '\"') {
                int m7996 = m7996(i2, str.length(), str);
                if (m7996 == -1) {
                    return false;
                }
                i2 = m7996 - 1;
            } else if (charAt == '(') {
                i3++;
            } else if (charAt == ')') {
                if (i3 != 0) {
                    i3--;
                }
            } else if (charAt == '[') {
                i4++;
            } else if (charAt != ']') {
                if (i3 != 0 || i4 != 0 || charAt != ';') {
                    if (i3 == 0 && i4 == 0 && charAt == ':') {
                        int m8012 = m8012(i5, i2, str);
                        int m8005 = m8005(m8012, i2, str);
                        if (m8012 < m8005) {
                            if (str2 == null || m7994(m8012, m8005, str, str2)) {
                                return true;
                            }
                        }
                    }
                }
                i5 = i2 + 1;
            } else if (i4 != 0) {
                i4--;
            }
            i2++;
        }
        return false;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static int m7991(String str, String str2) {
        int m7996;
        int i2;
        int m8005 = m8005(0, str.length(), str);
        if (m8005 == 0) {
            return -1;
        }
        int i3 = m8005 - 1;
        if (str.charAt(i3) != ')') {
            return -1;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < m8005) {
            char charAt = str.charAt(i4);
            if (charAt == '/' && (i2 = i4 + 1) < m8005 && str.charAt(i2) == '*') {
                i4 = m7995(i4 + 2, m8005, str);
                if (i4 == -1) {
                    return -1;
                }
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i4, str, false, m8005);
                    if (m7996 == -1) {
                        return -1;
                    }
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i4, m8005, str);
                    if (m7996 == -1) {
                        return -1;
                    }
                } else if (charAt == '[') {
                    i5++;
                } else if (charAt == ']') {
                    if (i5 == 0) {
                        return -1;
                    }
                    i5--;
                } else if (i5 != 0) {
                    continue;
                } else {
                    if (charAt == ':' && i6 == 0 && (i4 == 0 || str.charAt(i4 - 1) != ':')) {
                        int i7 = i4 + 1;
                        if (O(i7, str, str2) && str2.length() + i7 < m8005 && str.charAt(str2.length() + i7) == '(' && m8000(str2.length() + i7, m8005, str) == i3) {
                            return i4;
                        }
                    }
                    if (charAt == '(') {
                        i6++;
                    } else if (charAt != ')') {
                        continue;
                    } else {
                        if (i6 == 0) {
                            return -1;
                        }
                        i6--;
                    }
                }
                i4 = m7996 - 1;
            }
            i4++;
        }
        return -1;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m7992(char c) {
        return c >= '0' && c <= '9';
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean m7993(int i2, int i3, String str) {
        int i4;
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (charAt == '/' && (i4 = i2 + 1) < i3 && str.charAt(i4) == '*') {
                i2 = m7995(i2 + 2, i3, str);
                if (i2 == -1) {
                    break;
                }
            } else if (!m7986(charAt) && charAt != '#' && charAt != '.' && charAt != '[' && charAt != ']') {
                return true;
            }
            i2++;
        }
        return false;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean m7994(int i2, int i3, String str, String str2) {
        if (i3 - i2 != str2.length()) {
            return false;
        }
        for (int i4 = 0; i4 < str2.length(); i4++) {
            char charAt = str.charAt(i2 + i4);
            char charAt2 = str2.charAt(i4);
            if (charAt != charAt2) {
                if (charAt >= 'A' && charAt <= 'Z') {
                    charAt = (char) (charAt + ' ');
                }
                if (charAt2 >= 'A' && charAt2 <= 'Z') {
                    charAt2 = (char) (charAt2 + ' ');
                }
                if (charAt != charAt2) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m7995(int i2, int i3, String str) {
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= i3) {
                return -1;
            }
            if (str.charAt(i2) == '*' && str.charAt(i4) == '/') {
                return i4;
            }
            i2 = i4;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m7996(int i2, int i3, String str) {
        char charAt = str.charAt(i2);
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= i3) {
                return -1;
            }
            char charAt2 = str.charAt(i4);
            if (charAt2 == charAt) {
                return i2 + 2;
            }
            if (charAt2 == '\n' || charAt2 == '\r' || charAt2 == '\f') {
                return -1;
            }
            if (charAt2 == '\\') {
                int i5 = i2 + 2;
                if (i5 >= i3) {
                    return -1;
                }
                char charAt3 = str.charAt(i5);
                if (charAt3 == '\r') {
                    int i6 = i2 + 3;
                    i4 += (i6 >= i3 || str.charAt(i6) != '\n') ? 1 : 2;
                } else if (charAt3 == '\n' || charAt3 == '\f') {
                    i2 = i5;
                } else {
                    int m8003 = m8003(i4, str, true, i3);
                    if (m8003 == -1) {
                        return -1;
                    }
                    i2 = m8003 - 1;
                }
            }
            i2 = i4;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m7997(int i2, String str) {
        int m7996;
        int i3;
        int length = str.length();
        int i4 = 0;
        int i5 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt == '/' && (i3 = i2 + 1) < length && str.charAt(i3) == '*') {
                i2 = m7995(i2 + 2, length, str);
                if (i2 == -1) {
                    return length;
                }
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i2, str, false, length);
                    if (m7996 == -1) {
                        return length;
                    }
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i2, length, str);
                    if (m7996 == -1) {
                        return length;
                    }
                } else if (charAt == '[') {
                    i4++;
                } else if (charAt == ']') {
                    if (i4 != 0) {
                        i4--;
                    }
                } else if (i4 != 0) {
                    continue;
                } else if (charAt == '(') {
                    i5++;
                } else if (charAt == ')') {
                    if (i5 != 0) {
                        i5--;
                    }
                } else if (i5 == 0 && charAt == ',') {
                    return i2;
                }
                i2 = m7996 - 1;
            }
            i2++;
        }
        return length;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static int m7998(int i2, int i3, String str) {
        int m7996;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (charAt == '/' && (i4 = i2 + 1) < i3 && str.charAt(i4) == '*') {
                i2 = m7995(i2 + 2, i3, str);
                if (i2 == -1) {
                    break;
                }
                i2++;
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i2, str, false, i3);
                    if (m7996 == -1) {
                        break;
                    }
                    i2 = m7996 - 1;
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i2, i3, str);
                    if (m7996 == -1) {
                        break;
                    }
                    i2 = m7996 - 1;
                } else if (charAt == '[') {
                    i5++;
                } else if (charAt == ']') {
                    if (i5 == 0) {
                        break;
                    }
                    i5--;
                } else if (i5 != 0) {
                    continue;
                } else if (charAt == '(') {
                    i6++;
                } else if (charAt == ')') {
                    if (i6 == 0) {
                        break;
                    }
                    i6--;
                } else if (i6 != 0) {
                    continue;
                } else {
                    if (charAt == '{') {
                        return i2;
                    }
                    if (charAt == '}') {
                        break;
                    }
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m7999(int i2, int i3, String str) {
        int m7996;
        int i4;
        int i5 = i2 + 1;
        int i6 = 1;
        while (i5 < i3) {
            char charAt = str.charAt(i5);
            if (charAt == '/' && (i4 = i5 + 1) < i3 && str.charAt(i4) == '*') {
                i5 = m7995(i5 + 2, i3, str);
                if (i5 == -1) {
                    break;
                }
                i5++;
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i5, str, false, i3);
                    if (m7996 == -1) {
                        break;
                    }
                    i5 = m7996 - 1;
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i5, i3, str);
                    if (m7996 == -1) {
                        break;
                    }
                    i5 = m7996 - 1;
                } else if (charAt == '{') {
                    i6++;
                } else if (charAt == '}' && i6 - 1 == 0) {
                    return i5;
                }
                i5++;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m8000(int i2, int i3, String str) {
        int m7996;
        int i4;
        int i5 = i2 + 1;
        int i6 = 1;
        int i7 = 0;
        while (i5 < i3) {
            char charAt = str.charAt(i5);
            if (charAt == '/' && (i4 = i5 + 1) < i3 && str.charAt(i4) == '*') {
                i5 = m7995(i5 + 2, i3, str);
                if (i5 == -1) {
                    break;
                }
                i5++;
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i5, str, false, i3);
                    if (m7996 == -1) {
                        break;
                    }
                    i5 = m7996 - 1;
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i5, i3, str);
                    if (m7996 == -1) {
                        break;
                    }
                    i5 = m7996 - 1;
                } else if (charAt == '[') {
                    i7++;
                } else if (charAt == ']') {
                    if (i7 == 0) {
                        break;
                    }
                    i7--;
                } else if (i7 != 0) {
                    continue;
                } else if (charAt == '(') {
                    i6++;
                } else if (charAt == ')' && i6 - 1 == 0) {
                    return i5;
                }
                i5++;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x01d6, code lost:
    
        if (m8015(r14, r4, r22) == r4) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0212, code lost:
    
        r4 = r22.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0218, code lost:
    
        if (r4 == '*') goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x021c, code lost:
    
        if (r4 != '|') goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x021e, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0220, code lost:
    
        if (r3 >= r2) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0226, code lost:
    
        if (r22.charAt(r3) == '|') goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x022e, code lost:
    
        if (m7985(r4) != false) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0232, code lost:
    
        if (r4 == '_') goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0236, code lost:
    
        if (r4 >= 128) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x023a, code lost:
    
        if (r4 != '\\') goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x023c, code lost:
    
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0242, code lost:
    
        if (m8003(r3, r22, false, r2) == (-1)) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0248, code lost:
    
        if (r4 != '-') goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x024a, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x024c, code lost:
    
        if (r3 >= r2) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x024e, code lost:
    
        r4 = r22.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0256, code lost:
    
        if (m7985(r4) != false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0258, code lost:
    
        if (r4 == '_') goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x025a, code lost:
    
        if (r4 == '-') goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x025c, code lost:
    
        if (r4 >= 128) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0260, code lost:
    
        if (r4 != '\\') goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0262, code lost:
    
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0268, code lost:
    
        if (m8003(r3, r22, false, r2) == (-1)) goto L241;
     */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d2 A[EDGE_INSN: B:230:0x02d2->B:19:0x02d2 BREAK  A[LOOP:0: B:4:0x0018->B:17:0x02e7], SYNTHETIC] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m8001(int i2, String str) {
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int length = str.length();
        int i11 = -1;
        if (length != 0) {
            int[] iArr2 = new int[8];
            int[] iArr3 = new int[8];
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            boolean z2 = false;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i12 >= length) {
                    i3 = i11;
                    if (i13 == 0 && i14 == 0 && z2 && m7993(i15, length, str)) {
                        if (m8011(i15, length, i2, str)) {
                            return i16;
                        }
                        return 1;
                    }
                } else {
                    char charAt = str.charAt(i12);
                    if (charAt != '/' || (i10 = i12 + 1) >= length || str.charAt(i10) != '*') {
                        if (charAt != '\\') {
                            if (charAt != '\'' && charAt != '\"') {
                                if (charAt == '@' || charAt == ';' || charAt == '{' || charAt == '}' || (i13 == 0 && ((charAt == '#' || charAt == '.') && !m8008(i12 + 1, length, str)))) {
                                    break;
                                }
                                if (charAt != '[') {
                                    if (charAt != ']') {
                                        if (i13 == 0) {
                                            int i18 = 2;
                                            if (charAt == '(') {
                                                int i19 = i12 - 1;
                                                while (true) {
                                                    if (i19 < 0) {
                                                        break;
                                                    }
                                                    if (m8017(str.charAt(i19))) {
                                                        i19--;
                                                    } else if (str.charAt(i19) == ':' && (i19 <= 0 || str.charAt(i19 - 1) != ':')) {
                                                        int i20 = i19 + 1;
                                                        if (m7994(i20, i12, str, "has")) {
                                                            i9 = 1;
                                                            i18 = 1;
                                                        } else if (m7994(i20, i12, str, "nth-of-type")) {
                                                            i9 = 1;
                                                        }
                                                    }
                                                }
                                                i9 = 1;
                                                i18 = 0;
                                                if (i18 == i9 && i17 != 0) {
                                                    break;
                                                }
                                                int length2 = iArr2.length;
                                                if (i14 == length2) {
                                                    iArr2 = Arrays.copyOf(iArr2, length2 << 1);
                                                    iArr3 = Arrays.copyOf(iArr3, iArr3.length << i9);
                                                }
                                                iArr2[i14] = i18;
                                                iArr3[i14] = i12 + 1;
                                                i14++;
                                                if (i18 == i9) {
                                                    i17++;
                                                } else {
                                                    iArr = iArr3;
                                                    i3 = -1;
                                                    i12++;
                                                    i11 = i3;
                                                    iArr3 = iArr;
                                                }
                                            } else if (charAt == ')') {
                                                if (i14 == 0) {
                                                    break;
                                                }
                                                i14--;
                                                int i21 = iArr2[i14];
                                                if (i21 == 2) {
                                                    int m8015 = m8015(iArr3[i14], i12, str);
                                                    int i22 = m8015;
                                                    int i23 = i22;
                                                    while (true) {
                                                        if (i22 >= i12) {
                                                            iArr = iArr3;
                                                            i6 = i23;
                                                            break;
                                                        }
                                                        if (m7986(str.charAt(i22))) {
                                                            i22++;
                                                            iArr = iArr3;
                                                        } else {
                                                            iArr = iArr3;
                                                            if (str.charAt(i22) == '/' && (i8 = i22 + 1) < i12 && str.charAt(i8) == '*') {
                                                                int m7995 = m7995(i22 + 2, i12, str);
                                                                if (m7995 == -1) {
                                                                    i6 = i12;
                                                                    break;
                                                                }
                                                                i7 = m7995 + 1;
                                                            } else {
                                                                i23 = i22 + 1;
                                                                i7 = i23;
                                                            }
                                                            i22 = i7;
                                                        }
                                                        iArr3 = iArr;
                                                    }
                                                    if (m8015 < i6) {
                                                        if (!m7994(m8015, i6, str, "odd") && !m7994(m8015, i6, str, "even")) {
                                                            if (str.charAt(m8015) == '+' || str.charAt(m8015) == '-') {
                                                                m8015++;
                                                            }
                                                            if (m8015 < i6 && !m7986(str.charAt(m8015))) {
                                                                int i24 = m8015;
                                                                while (i24 < i6 && m7992(str.charAt(i24))) {
                                                                    i24++;
                                                                }
                                                                z = i24 > m8015;
                                                                if (i24 != i6) {
                                                                    if (str.charAt(i24) == 'n' || str.charAt(i24) == 'N') {
                                                                        int m80152 = m8015(i24 + 1, i6, str);
                                                                        if (m80152 != i6) {
                                                                            char charAt2 = str.charAt(m80152);
                                                                            if (charAt2 == '+' || charAt2 == '-') {
                                                                                int m80153 = m8015(m80152 + 1, i6, str);
                                                                                int i25 = m80153;
                                                                                while (i25 < i6 && m7992(str.charAt(i25))) {
                                                                                    i25++;
                                                                                }
                                                                                if (i25 != m80153) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (!z) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z = true;
                                                        if (!z) {
                                                        }
                                                    }
                                                    z = false;
                                                    if (!z) {
                                                    }
                                                } else {
                                                    iArr = iArr3;
                                                }
                                                if (i21 == 1) {
                                                    i17--;
                                                }
                                                int i26 = i12 + 1;
                                                while (i26 < length) {
                                                    char charAt3 = str.charAt(i26);
                                                    if (!m7986(charAt3)) {
                                                        if (charAt3 != '/' || (i5 = i26 + 1) >= length || str.charAt(i5) != '*') {
                                                            break;
                                                        }
                                                        int m79952 = m7995(i26 + 2, length, str);
                                                        if (m79952 == -1) {
                                                            break;
                                                        }
                                                        i26 = m79952 + 1;
                                                    } else {
                                                        break;
                                                    }
                                                }
                                                i3 = -1;
                                            }
                                        }
                                        iArr = iArr3;
                                        if (i13 == 0 && i17 != 0 && charAt == ':' && (((i4 = i12 + 1) < length && str.charAt(i4) == ':') || m8006(i4, length, str, "before") || m8006(i4, length, str, "after") || m8006(i4, length, str, "first-line") || m8006(i4, length, str, "first-letter"))) {
                                            break;
                                        }
                                        if (i13 == 0 && i14 == 0) {
                                            if (charAt == '>' || charAt == '+' || charAt == '~') {
                                                if (!z2) {
                                                    break;
                                                }
                                                z2 = false;
                                            } else if (charAt == ',') {
                                                if (!z2 || !m7993(i15, i12, str)) {
                                                    break;
                                                }
                                                if (!m8011(i15, i12, i2, str)) {
                                                    i16 = 1;
                                                }
                                                i15 = i12 + 1;
                                                z2 = false;
                                            } else if (!m7986(charAt)) {
                                                z2 = true;
                                            }
                                        }
                                        i3 = -1;
                                    } else {
                                        if (i13 == 0) {
                                            break;
                                        }
                                        i13--;
                                    }
                                } else {
                                    if (i13 == 0 && i14 == 0) {
                                        z2 = true;
                                    }
                                    i13++;
                                }
                                iArr = iArr3;
                                i3 = -1;
                            } else {
                                iArr = iArr3;
                                int m7996 = m7996(i12, length, str);
                                i3 = -1;
                                if (m7996 == -1) {
                                    break;
                                }
                                if (i13 == 0 && i14 == 0) {
                                    z2 = true;
                                }
                                i12 = m7996 - 1;
                            }
                        } else {
                            int m8003 = m8003(i12, str, false, length);
                            if (m8003 == i11) {
                                break;
                            }
                            if (i13 == 0 && i14 == 0) {
                                z2 = true;
                            }
                            i12 = m8003 - 1;
                            iArr = iArr3;
                            i3 = -1;
                        }
                    } else {
                        i12 = m7995(i12 + 2, length, str);
                        if (i12 == i11) {
                            break;
                        }
                        iArr = iArr3;
                        i3 = -1;
                    }
                    i12++;
                    i11 = i3;
                    iArr3 = iArr;
                }
            }
            i3 = -1;
        } else {
            i3 = -1;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x00d6, code lost:
    
        continue;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m8002(int i2, int i3, String str, StringBuilder sb) {
        int m7996;
        int m8012;
        int i4;
        int i5 = i2;
        int i6 = i5;
        int i7 = 0;
        while (i5 < i3) {
            char charAt = str.charAt(i5);
            if (charAt == '/' && (i4 = i5 + 1) < i3 && str.charAt(i4) == '*') {
                i5 = m7995(i5 + 2, i3, str);
                if (i5 == -1) {
                    return false;
                }
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i5, str, false, i3);
                    if (m7996 == -1) {
                        return false;
                    }
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i5, i3, str);
                    if (m7996 == -1) {
                        return false;
                    }
                } else if (charAt == '[') {
                    i7++;
                } else if (charAt == ']') {
                    if (i7 > 0) {
                        i7--;
                    }
                } else if (i7 == 0 && charAt == ':' && (i5 <= i2 || str.charAt(i5 - 1) != ':')) {
                    int i8 = i5 + 1;
                    int i9 = i8;
                    while (true) {
                        if (i9 >= i3) {
                            break;
                        }
                        if (m8017(str.charAt(i9))) {
                            i9++;
                        } else if (str.charAt(i9) == '(') {
                            boolean m7994 = m7994(i8, i9, str, "-abp-has");
                            boolean m79942 = m7994(i8, i9, str, "if-not");
                            if (m7994 || m79942 || m7994(i8, i9, str, "if")) {
                                int m8000 = m8000(i9, i3, str);
                                if (m8000 == -1) {
                                    return false;
                                }
                                if (m7994 && (m8012 = m8012(i9 + 1, m8000, str)) < m8000 && (str.charAt(m8012) == '+' || str.charAt(m8012) == '~')) {
                                    return false;
                                }
                                sb.append((CharSequence) str, i6, i5);
                                sb.append(m79942 ? ":not(:has(" : ":has(");
                                if (!m8002(i9 + 1, m8000, str, sb)) {
                                    return false;
                                }
                                sb.append(m79942 ? "))" : ")");
                                i6 = m8000 + 1;
                                i5 = m8000;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                i5 = m7996 - 1;
            }
            i5++;
        }
        sb.append((CharSequence) str, i6, i3);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
    
        if (m7986(r6.charAt(r0)) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r6.charAt(r0) != '\r') goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        r5 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r5 >= r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        if (r6.charAt(r5) != '\n') goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x004f, code lost:
    
        if (r7 != false) goto L31;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m8003(int i2, String str, boolean z, int i3) {
        int i4 = i2 + 1;
        if (i4 < i3) {
            char charAt = str.charAt(i4);
            if (charAt != '\n' && charAt != '\r' && charAt != '\f') {
                if (m7987(charAt)) {
                    for (int i5 = 0; i4 < i3 && i5 < 6 && m7987(str.charAt(i4)); i5++) {
                        i4++;
                    }
                    return i4;
                }
            }
            return i2 + 2;
        }
        return -1;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static String m8004(String str) {
        int i2;
        int m7996;
        int m8012;
        int m8005;
        int i3;
        int i4;
        int indexOf = str.indexOf(58);
        while (true) {
            i2 = -1;
            if (indexOf == -1) {
                break;
            }
            int i5 = indexOf + 1;
            if (O(i5, str, "upward(") || O(i5, str, "nth-ancestor(")) {
                break;
            }
            indexOf = str.indexOf(58, i5);
        }
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            char charAt = str.charAt(i7);
            if (charAt == '/' && (i4 = i7 + 1) < length && str.charAt(i4) == '*') {
                i7 = m7995(i7 + 2, length, str);
                if (i7 == -1) {
                    break;
                }
                i7++;
            } else {
                if (charAt == '\\') {
                    m7996 = m8003(i7, str, false, length);
                    if (m7996 == -1) {
                        break;
                    }
                    i7 = m7996 - 1;
                } else if (charAt == '\'' || charAt == '\"') {
                    m7996 = m7996(i7, length, str);
                    if (m7996 == -1) {
                        break;
                    }
                    i7 = m7996 - 1;
                } else if (charAt == '[') {
                    i8++;
                } else if (charAt == ']') {
                    if (i8 == 0) {
                        break;
                    }
                    i8--;
                } else if (i8 != 0) {
                    continue;
                } else if (charAt == '(') {
                    i9++;
                } else if (charAt == ')') {
                    if (i9 == 0) {
                        break;
                    }
                    i9--;
                } else if (i9 != 0) {
                    continue;
                } else {
                    if (charAt == ',') {
                        break;
                    }
                    if (charAt == ':' && (i7 <= 0 || str.charAt(i7 - 1) != ':')) {
                        int i10 = i7 + 1;
                        int i11 = i10;
                        while (i11 < length && m8017(str.charAt(i11))) {
                            i11++;
                        }
                        if (i11 != i10 && i11 < length && str.charAt(i11) == '(' && (m7994(i10, i11, str, "upward") || m7994(i10, i11, str, "nth-ancestor"))) {
                            int m8000 = m8000(i11, length, str);
                            if (m8000 != -1) {
                                int i12 = m8000 + 1;
                                while (i12 < length) {
                                    if (!m7986(str.charAt(i12))) {
                                        if (str.charAt(i12) != '/' || (i3 = i12 + 1) >= length || str.charAt(i3) != '*') {
                                            break;
                                        }
                                        i12 = m7995(i12 + 2, length, str);
                                        if (i12 == -1) {
                                            break;
                                        }
                                    }
                                    i12++;
                                }
                                i2 = i12;
                                if (i2 == length && m8012 < (m8005 = m8005((m8012 = m8012(0, i7, str)), i7, str)) && m7993(m8012, m8005, str)) {
                                    int m80122 = m8012(i11 + 1, m8000, str);
                                    int i13 = m80122;
                                    while (i13 < m8000 && m7992(str.charAt(i13))) {
                                        i6 = (str.charAt(i13) + (i6 * 10)) - 48;
                                        if (i6 > 255) {
                                            break;
                                        }
                                        i13++;
                                    }
                                    if (i13 != m80122 && i6 != 0 && m8012(i13, m8000, str) == m8000) {
                                        StringBuilder sb = new StringBuilder(((i6 - 1) << 2) + (m8005 - m8012) + 18);
                                        sb.append("*:has(");
                                        for (int i14 = 1; i14 < i6; i14++) {
                                            sb.append("> * ");
                                        }
                                        sb.append("> :is(");
                                        sb.append((CharSequence) str, m8012, m8005);
                                        sb.append("))");
                                        return sb.toString();
                                    }
                                }
                            }
                        }
                    }
                }
                i7++;
            }
        }
        return null;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static int m8005(int i2, int i3, String str) {
        while (i3 > i2) {
            int i4 = i3 - 1;
            if (!m7986(str.charAt(i4))) {
                break;
            }
            i3 = i4;
        }
        return i3;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static boolean m8006(int i2, int i3, String str, String str2) {
        int length = str2.length() + i2;
        return length <= i3 && m7994(i2, length, str, str2) && (length == i3 || !m8017(str.charAt(length)));
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static String m8007(String str) {
        int indexOf = str.indexOf(58);
        while (indexOf != -1) {
            int i2 = indexOf + 1;
            if (O(i2, str, "-abp-has(") || O(i2, str, "if(") || O(i2, str, "if-not(")) {
                StringBuilder sb = new StringBuilder(str.length() + 8);
                return !m8002(0, str.length(), str, sb) ? "" : sb.toString();
            }
            indexOf = str.indexOf(58, i2);
        }
        return null;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static boolean m8008(int i2, int i3, String str) {
        int i4;
        if (i2 >= i3) {
            return false;
        }
        char charAt = str.charAt(i2);
        if (!m7985(charAt) && charAt != '_' && charAt < 128) {
            if (charAt == '\\') {
                if (m8003(i2, str, false, i3) == -1) {
                    return false;
                }
            } else {
                if (charAt != '-' || (i4 = i2 + 1) >= i3) {
                    return false;
                }
                char charAt2 = str.charAt(i4);
                if (!m7985(charAt2) && charAt2 != '_' && charAt2 != '-' && charAt2 < 128 && (charAt2 != '\\' || m8003(i4, str, false, i3) == -1)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static boolean m8009(String str) {
        if (str.length() == 0 || str.indexOf(92) != -1 || str.indexOf("/*") != -1) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt == '\'' || charAt == '\"') {
                int m7996 = m7996(i2, str.length(), str);
                if (m7996 == -1) {
                    return false;
                }
                i2 = m7996 - 1;
            } else {
                if (charAt == '{' || charAt == '}' || charAt == ';' || charAt == '@') {
                    return false;
                }
                if (charAt == '(') {
                    i3++;
                } else if (charAt == ')') {
                    if (i3 == 0) {
                        return false;
                    }
                    i3--;
                } else if (charAt == '[') {
                    i4++;
                } else if (charAt != ']') {
                    continue;
                } else {
                    if (i4 == 0) {
                        return false;
                    }
                    i4--;
                }
            }
            i2++;
        }
        return i3 == 0 && i4 == 0;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static boolean m8010(String str) {
        String str2;
        if (str.length() == 0 || str.indexOf(92) != -1 || str.indexOf("/*") != -1) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '/') {
                int i3 = i2 + 1;
                while (i3 < str.length() && m7986(str.charAt(i3))) {
                    i3++;
                }
                if (i3 < str.length() && str.charAt(i3) == '/') {
                    return false;
                }
            }
        }
        int i4 = 0;
        while (i4 < str.length()) {
            if (str.charAt(i4) == '(') {
                int i5 = i4;
                while (i5 > 0) {
                    int i6 = i5 - 1;
                    char charAt = str.charAt(i6);
                    if (!m7985(charAt) && !m7992(charAt) && charAt != '-' && charAt != '_') {
                        break;
                    }
                    i5 = i6;
                }
                if (i5 != i4) {
                    int i7 = i4 - i5;
                    if (i7 == 3) {
                        str2 = str;
                        if (str2.regionMatches(true, i5, "url", 0, 3)) {
                            return false;
                        }
                    } else {
                        str2 = str;
                    }
                    if (i7 == 5 && str2.regionMatches(true, i5, "image", 0, 5)) {
                        return false;
                    }
                    if (i7 == 9 && str2.regionMatches(true, i5, "image-set", 0, 9)) {
                        return false;
                    }
                    if (i7 == 10 && str2.regionMatches(true, i5, "cross-fade", 0, 10)) {
                        return false;
                    }
                    if (i7 == 17 && str2.regionMatches(true, i5, "-webkit-image-set", 0, 17)) {
                        return false;
                    }
                    if (i7 == 18 && str2.regionMatches(true, i5, "-webkit-cross-fade", 0, 18)) {
                        return false;
                    }
                    i4++;
                    str = str2;
                }
            }
            str2 = str;
            i4++;
            str = str2;
        }
        String str3 = str;
        int length = str3.length();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < length) {
            char charAt2 = str3.charAt(i8);
            if (charAt2 == '\'' || charAt2 == '\"') {
                int m7996 = m7996(i8, length, str3);
                if (m7996 == -1) {
                    return false;
                }
                i8 = m7996 - 1;
            } else {
                if (charAt2 == '{' || charAt2 == '}') {
                    return false;
                }
                if (charAt2 == '(') {
                    i9++;
                } else if (charAt2 == ')') {
                    if (i9 == 0) {
                        return false;
                    }
                    i9--;
                } else if (charAt2 == '[') {
                    i10++;
                } else if (charAt2 != ']') {
                    continue;
                } else {
                    if (i10 == 0) {
                        return false;
                    }
                    i10--;
                }
            }
            i8++;
        }
        return i9 == 0 && i10 == 0 && m7990(str3, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.lq] */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static boolean m8011(int i2, int i3, int i4, String str) {
        ?? obj = new Object();
        obj.f9089 = str;
        obj.f9092 = i2;
        obj.f9091 = i3;
        obj.f9090 = i4;
        obj.m6805();
        if (obj.m6800()) {
            while (true) {
                boolean m6805 = obj.m6805();
                int i5 = obj.f9092;
                if (i5 == obj.f9091) {
                    return true;
                }
                char charAt = ((String) obj.f9089).charAt(i5);
                if (charAt != '>' && charAt != '+' && charAt != '~') {
                    if (!m6805 || !obj.m6800()) {
                        break;
                    }
                } else {
                    obj.f9092++;
                    obj.m6805();
                    if (!obj.m6800()) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static int m8012(int i2, int i3, String str) {
        while (i2 < i3 && m7986(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        r5 = new java.lang.StringBuilder(r0 + 16);
        r5.append((java.lang.CharSequence) r7, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r1 = r7.codePointAt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r1 > 127) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1 == 92) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r6 = (char) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r5.append(r6);
        r2 = r2 + java.lang.Character.charCount(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        r5.append('\\');
        r5.append(java.lang.Integer.toHexString(r1));
        r6 = ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        return r5.toString();
     */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m8013(String str) {
        char charAt;
        int length = str.length();
        int i2 = 0;
        while (i2 < length && (charAt = str.charAt(i2)) <= 127 && charAt != '\\') {
            i2++;
        }
        return str;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static qm m8014(String str, boolean z) {
        String str2;
        int m7999;
        int m7998;
        int m8012;
        int m8005;
        int m79992;
        int m80122;
        int m80123 = m8012(0, str.length(), str);
        int m80052 = m8005(m80123, str.length(), str);
        if (m80123 >= m80052) {
            return null;
        }
        int i2 = m80123 + 6;
        if (i2 > m80052 || str.charAt(m80123) != '@' || !m7994(m80123 + 1, i2, str, "media") || (i2 != m80052 && m8017(str.charAt(i2)))) {
            str2 = null;
        } else {
            if (!z || (m7998 = m7998(i2, m80052, str)) == -1 || m8012 >= (m8005 = m8005((m8012 = m8012(i2, m7998, str)), m7998, str))) {
                return null;
            }
            String substring = str.substring(m8012, m8005);
            if (!m8009(substring) || (m79992 = m7999(m7998, m80052, str)) != m80052 - 1 || m80122 >= (m80052 = m8005((m80122 = m8012(m7998 + 1, m79992, str)), m79992, str))) {
                return null;
            }
            m80123 = m80122;
            str2 = substring;
        }
        int m79982 = m7998(m80123, m80052, str);
        if (m79982 == -1 || (m7999 = m7999(m79982, m80052, str)) != m80052 - 1) {
            return null;
        }
        int m80124 = m8012(m80123, m79982, str);
        int m80053 = m8005(m80124, m79982, str);
        int m80125 = m8012(m79982 + 1, m7999, str);
        int m80054 = m8005(m80125, m7999, str);
        if (m80124 >= m80053 || m80125 >= m80054) {
            return null;
        }
        String substring2 = str.substring(m80125, m80054);
        if (m8010(substring2)) {
            return new qm(str.substring(m80124, m80053), substring2, str2, m7990(substring2, "remove"));
        }
        return null;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static int m8015(int i2, int i3, String str) {
        int i4;
        while (i2 < i3) {
            if (!m7986(str.charAt(i2))) {
                if (str.charAt(i2) != '/' || (i4 = i2 + 1) >= i3 || str.charAt(i4) != '*') {
                    break;
                }
                i2 = m7995(i2 + 2, i3, str);
                if (i2 == -1) {
                    return i3;
                }
            }
            i2++;
        }
        return i2;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static boolean m8016(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt != ' ' && charAt != '#' && charAt != '.' && charAt != '[' && charAt != ']') {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static boolean m8017(char c) {
        return c == '-' || c == '_' || c == '\\' || m7985(c) || m7992(c) || c >= 128;
    }
}
