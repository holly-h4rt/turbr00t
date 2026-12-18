package i;

import java.util.ArrayList;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s31 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f13318 = new ArrayList(15);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f13317 = 14;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f13319 = -1;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f13316 = -1;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f13315 = -1;

    public s31() {
        for (int i2 = 0; i2 < 15; i2++) {
            this.f13318.add(new StringBuilder(32));
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m9097(int i2) {
        return (Integer.bitCount(i2 & 255) & 1) == 1;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9098() {
        int i2 = this.f13317;
        if (i2 < 14) {
            this.f13317 = i2 + 1;
            return;
        }
        ArrayList arrayList = this.f13318;
        arrayList.remove(0);
        arrayList.add(new StringBuilder(32));
        this.f13317 = 14;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9099(int i2, int i3, int i4) {
        int i5 = this.f13319;
        if (i5 < 0) {
            this.f13319 = i2;
            i5 = i2;
        }
        if (i2 != i5 || !m9097(i4)) {
            return false;
        }
        if (!m9097(i3)) {
            i3 = 127;
        }
        int i6 = i3 & 127;
        int i7 = i4 & 127;
        ArrayList arrayList = this.f13318;
        if (!(i6 == 20 || i6 == 21 || i6 == 28) || i7 < 32 || i7 > 47) {
            this.f13316 = -1;
            this.f13315 = -1;
            if (i6 >= 17 && i6 <= 19) {
                if (i6 == 18 || i6 == 19) {
                    StringBuilder sb = (StringBuilder) arrayList.get(this.f13317);
                    if (sb.length() > 0) {
                        sb.setLength(sb.length() - 1);
                    }
                }
                m9100(i7, i6 == 17 ? 1 : i6 == 18 ? 2 : 3);
            } else if (i6 >= 32) {
                m9100(i6, 0);
                if (i7 != 0) {
                    m9100(i7, 0);
                }
            } else {
                if (i6 != 23 || i7 < 33 || i7 > 35) {
                    return false;
                }
                for (int i8 = 0; i8 < i7 - 32; i8++) {
                    m9100(32, 0);
                }
            }
        } else {
            if (i6 == this.f13316 && i7 == this.f13315) {
                return false;
            }
            this.f13316 = i6;
            this.f13315 = i7;
            if (i7 != 33) {
                switch (i7) {
                    case 44:
                    case 46:
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((StringBuilder) it.next()).setLength(0);
                        }
                        this.f13317 = 14;
                        break;
                    case 45:
                        m9098();
                        break;
                    case 47:
                        break;
                    default:
                        return false;
                }
            } else {
                StringBuilder sb2 = (StringBuilder) arrayList.get(this.f13317);
                if (sb2.length() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9100(int i2, int i3) {
        String str;
        int i4 = this.f13317;
        ArrayList arrayList = this.f13318;
        StringBuilder sb = (StringBuilder) arrayList.get(i4);
        if (sb.length() >= 32) {
            m9098();
            sb = (StringBuilder) arrayList.get(this.f13317);
        }
        if (i2 >= 0 && i2 <= 127) {
            if (i3 == 1) {
                switch (i2) {
                    case 48:
                        str = "®";
                        break;
                    case 49:
                        str = "°";
                        break;
                    case 50:
                        str = "½";
                        break;
                    case 51:
                        str = "¿";
                        break;
                    case 52:
                        str = "™";
                        break;
                    case 53:
                        str = "¢";
                        break;
                    case 54:
                        str = "£";
                        break;
                    case 55:
                        str = "♪";
                        break;
                    case 56:
                        str = "à";
                        break;
                    case 57:
                        str = " ";
                        break;
                    case 58:
                        str = "è";
                        break;
                    case 59:
                        str = "â";
                        break;
                    case 60:
                        str = "ê";
                        break;
                    case 61:
                        str = "î";
                        break;
                    case 62:
                        str = "ô";
                        break;
                    case 63:
                        str = "û";
                        break;
                }
            } else if (i3 == 2) {
                switch (i2) {
                    case 32:
                        str = "Á";
                        break;
                    case 33:
                        str = "É";
                        break;
                    case 34:
                        str = "Ó";
                        break;
                    case 35:
                        str = "Ú";
                        break;
                    case 36:
                        str = "Ü";
                        break;
                    case 37:
                        str = "ü";
                        break;
                    case 38:
                        str = "´";
                        break;
                    case 39:
                        str = "¡";
                        break;
                    case 40:
                        str = "*";
                        break;
                    case 41:
                        str = "‘";
                        break;
                    case 42:
                        str = "-";
                        break;
                    case 43:
                        str = "©";
                        break;
                    case 44:
                        str = "℠";
                        break;
                    case 45:
                        str = "·";
                        break;
                    case 46:
                        str = "“";
                        break;
                    case 47:
                        str = "”";
                        break;
                    case 48:
                        str = "À";
                        break;
                    case 49:
                        str = "Â";
                        break;
                    case 50:
                        str = "Ç";
                        break;
                    case 51:
                        str = "È";
                        break;
                    case 52:
                        str = "Ê";
                        break;
                    case 53:
                        str = "Ë";
                        break;
                    case 54:
                        str = "ë";
                        break;
                    case 55:
                        str = "Î";
                        break;
                    case 56:
                        str = "Ï";
                        break;
                    case 57:
                        str = "ï";
                        break;
                    case 58:
                        str = "Ô";
                        break;
                    case 59:
                        str = "Ù";
                        break;
                    case 60:
                        str = "ù";
                        break;
                    case 61:
                        str = "Û";
                        break;
                    case 62:
                        str = "«";
                        break;
                    case 63:
                        str = "»";
                        break;
                }
            } else if (i3 == 3) {
                switch (i2) {
                    case 32:
                        str = "Ã";
                        break;
                    case 33:
                        str = "ã";
                        break;
                    case 34:
                        str = "Í";
                        break;
                    case 35:
                        str = "Ì";
                        break;
                    case 36:
                        str = "ì";
                        break;
                    case 37:
                        str = "Ò";
                        break;
                    case 38:
                        str = "ò";
                        break;
                    case 39:
                        str = "Õ";
                        break;
                    case 40:
                        str = "õ";
                        break;
                    case 41:
                        str = "{";
                        break;
                    case 42:
                        str = "}";
                        break;
                    case 43:
                        str = "\\";
                        break;
                    case 44:
                        str = "^";
                        break;
                    case 45:
                        str = "_";
                        break;
                    case 46:
                        str = "|";
                        break;
                    case 47:
                        str = "~";
                        break;
                    case 48:
                        str = "Ä";
                        break;
                    case 49:
                        str = "ä";
                        break;
                    case 50:
                        str = "Ö";
                        break;
                    case 51:
                        str = "ö";
                        break;
                    case 52:
                        str = "ß";
                        break;
                    case 53:
                        str = "¥";
                        break;
                    case 54:
                        str = "¤";
                        break;
                    case 55:
                        str = "¦";
                        break;
                    case 56:
                        str = "Å";
                        break;
                    case 57:
                        str = "å";
                        break;
                    case 58:
                        str = "Ø";
                        break;
                    case 59:
                        str = "ø";
                        break;
                    case 60:
                        str = "┌";
                        break;
                    case 61:
                        str = "┐";
                        break;
                    case 62:
                        str = "└";
                        break;
                    case 63:
                        str = "┘";
                        break;
                }
            } else if (i2 == 39) {
                str = "’";
            } else if (i2 == 42) {
                str = "á";
            } else if (i2 != 92) {
                switch (i2) {
                    case 94:
                        str = "í";
                        break;
                    case 95:
                        str = "ó";
                        break;
                    case 96:
                        str = "ú";
                        break;
                    default:
                        switch (i2) {
                            case R.styleable.AppCompatTheme_windowFixedWidthMinor /* 123 */:
                                str = "ç";
                                break;
                            case R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                                str = "÷";
                                break;
                            case R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                                str = "Ñ";
                                break;
                            case R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                                str = "ñ";
                                break;
                            case 127:
                                str = "█";
                                break;
                            default:
                                str = Character.toString((char) i2);
                                break;
                        }
                }
            } else {
                str = "é";
            }
            sb.append(str);
        }
        str = "";
        sb.append(str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String m9101() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f13318.iterator();
        while (it.hasNext()) {
            String trim = ((StringBuilder) it.next()).toString().trim();
            if (!trim.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(trim);
            }
        }
        return sb.toString();
    }
}
