package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r9 implements zj2 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final int[] f12798 = {12353, 12354, 12355, 12356, 12357, 12358, 12359, 12360, 12361, 12362, 12363, 12364, 12365, 12366, 12367, 12368, 12369, 12370, 12371, 12372, 12373, 12374, 12375, 12376, 12377, 12378, 12379, 12380, 12381, 12382, 12383, 12384, 12385, 12386, 12387, 12388, 12389, 12390, 12391, 12392, 12393, 12394, 12395, 12396, 12397, 12398, 12399, 12400, 12401, 12402, 12403, 12404, 12405, 12406, 12407, 12408, 12409, 12410, 12411, 12412, 12413, 12414, 12415, 12416, 12417, 12418, 12419, 12420, 12421, 12422, 12423, 12424, 12425, 12426, 12427, 12428, 12429, 12430, 12431, 12432, 12433, 12434, 12435, 12288, 12288, 12288, 12445, 12446, 12540, 12290, 12300, 12301, 12289, 12539};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final int[] f12799 = {12449, 12450, 12451, 12452, 12453, 12454, 12455, 12456, 12457, 12458, 12459, 12460, 12461, 12462, 12463, 12464, 12465, 12466, 12467, 12468, 12469, 12470, 12471, 12472, 12473, 12474, 12475, 12476, 12477, 12478, 12479, 12480, 12481, 12482, 12483, 12484, 12485, 12486, 12487, 12488, 12489, 12490, 12491, 12492, 12493, 12494, 12495, 12496, 12497, 12498, 12499, 12500, 12501, 12502, 12503, 12504, 12505, 12506, 12507, 12508, 12509, 12510, 12511, 12512, 12513, 12514, 12515, 12516, 12517, 12518, 12519, 12520, 12521, 12522, 12523, 12524, 12525, 12526, 12527, 12528, 12529, 12530, 12531, 12532, 12533, 12534, 12541, 12542, 12540, 12290, 12300, 12301, 12289, 12539};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12800;

    public /* synthetic */ r9(int i2) {
        this.f12800 = i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static byte[] m8771(q9 q9Var) {
        int i2;
        if (q9Var.m8381() < 24) {
            return new byte[0];
        }
        int m8380 = q9Var.m8380(24);
        if (m8380 < 0 || q9Var.m8381() < (i2 = m8380 << 3)) {
            return new byte[0];
        }
        byte[] bArr = new byte[m8380];
        int i3 = q9Var.f12126 + i2;
        int i4 = 0;
        while (q9Var.f12126 + 40 <= i3) {
            int m83802 = q9Var.m8380(8);
            int m83803 = q9Var.m8380(8);
            int m83804 = q9Var.m8380(24);
            if (m83802 == 31 && m83804 >= 0) {
                int i5 = m83804 << 3;
                if (q9Var.f12126 + i5 <= i3) {
                    if (m83803 == 32) {
                        int i6 = 0;
                        while (i6 < m83804) {
                            bArr[i4] = (byte) q9Var.m8380(8);
                            i6++;
                            i4++;
                        }
                    } else {
                        q9Var.m8383(i5);
                    }
                }
            }
            return new byte[0];
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, 0, bArr2, 0, i4);
        return bArr2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8772(StringBuilder sb, int i2, int i3) {
        int i4;
        if (i3 < 0 || i3 >= 94) {
            return;
        }
        if (i2 == 1) {
            i4 = i3 == 59 ? 65509 : i3 == 93 ? 65507 : i3 + 65281;
            if (i4 <= 0) {
                return;
            }
        } else if (i2 == 2) {
            i4 = f12798[i3];
            if (i4 <= 0) {
                return;
            }
        } else if (i2 != 3 || (i4 = f12799[i3]) <= 0) {
            return;
        }
        sb.appendCodePoint(i4);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static long m8773(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0222, code lost:
    
        if (r11 != 2) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x034b, code lost:
    
        r1.m8131(r8, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x035b, code lost:
    
        r1.m8131(r8, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0360, code lost:
    
        r1.m8131(r8, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0364, code lost:
    
        r1.m8131(r8, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0228, code lost:
    
        if (r0.m8383(40) != false) goto L112;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:162:0x0331. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:174:0x0334. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:175:0x0337. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:117:0x027f  */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        String str;
        byte[] bArr2;
        int i2;
        int i3;
        int m8132;
        int i4;
        int m8380;
        int i5;
        int i6 = 0;
        int i7 = 8;
        if (this.f12800 != 0) {
            int length = bArr.length;
            if (length >= 2) {
                if (length >= 10) {
                    long m8773 = m8773(0, bArr);
                    long m87732 = m8773(4, bArr);
                    long j = 0;
                    if (m8773 > 0) {
                        long j2 = 3600000;
                        if (m8773 < 3600000 && m87732 >= 2 && m87732 <= length - 8) {
                            ArrayList arrayList = new ArrayList();
                            long j3 = 0;
                            while (true) {
                                int i8 = i6 + 10;
                                if (i8 > length) {
                                    return arrayList;
                                }
                                long m87733 = m8773(i6, bArr);
                                long j4 = j;
                                long m87734 = m8773(i6 + 4, bArr);
                                int i9 = i6 + 8;
                                int i10 = (bArr[i6 + 9] & 255) | ((bArr[i9] & 255) << i7);
                                if (m87733 <= j4 || m87733 > j2 || m87734 < 2 || i10 < 0) {
                                    return arrayList;
                                }
                                int i11 = i7;
                                if (i9 + m87734 > length) {
                                    return arrayList;
                                }
                                if (i10 > 0 && i8 <= length) {
                                    String trim = qe3.m8484(bArr, i8, Math.min((int) Math.min(i10, m87734 - 2), (length - i9) - 2)).trim();
                                    if (!trim.isEmpty()) {
                                        arrayList.add(new cj0(j3, j3 + m87733, Collections.singletonList(new ry(zj2.m10391(trim), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                                    }
                                }
                                i6 = ((int) m87734) + i9;
                                j3 += m87733;
                                i7 = i11;
                                j = j4;
                                j2 = 3600000;
                            }
                        }
                    }
                }
                int i12 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                if (i12 > 0) {
                    String trim2 = qe3.m8484(bArr, 2, Math.min(i12, length - 2)).trim();
                    if (!trim2.isEmpty()) {
                        return Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(zj2.m10391(trim2), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                    }
                }
            }
        } else {
            String m8530 = qe3.m8530(qe3.m8484(bArr, 0, bArr.length));
            StringBuilder sb = new StringBuilder();
            String[] split = m8530.split("\r?\n", -1);
            int length2 = split.length;
            int i13 = 0;
            while (true) {
                str = "";
                if (i13 >= length2) {
                    break;
                }
                String trim3 = split[i13].trim();
                if (trim3.regionMatches(true, 0, "Dialogue:", 0, 9)) {
                    String trim4 = trim3.substring(9).trim();
                    int i14 = i6;
                    int i15 = i14;
                    while (true) {
                        if (i14 >= trim4.length()) {
                            i5 = -1;
                            break;
                        }
                        if (trim4.charAt(i14) == ',') {
                            int i16 = i15 + 1;
                            if (i16 == 9) {
                                i5 = i14 + 1;
                                break;
                            }
                            i15 = i16;
                        }
                        i14++;
                    }
                    if (i5 >= 0) {
                        trim4 = trim4.substring(i5);
                    }
                    String replaceAll = trim4.replace("\\N", "\n").replace("\\n", "\n").replaceAll("\\{[^}]*\\}", "");
                    if (!replaceAll.isEmpty()) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(replaceAll);
                    }
                }
                i13++;
                i6 = 0;
            }
            String sb2 = sb.toString();
            if (sb2.isEmpty()) {
                q9 q9Var = new q9(bArr);
                if (q9Var.m8381() >= 24 && (((m8380 = q9Var.m8380(8)) == 128 || m8380 == 129) && q9Var.m8380(8) == 255 && q9Var.m8381() >= 8)) {
                    q9Var.m8383(4);
                    if (q9Var.m8383(q9Var.m8380(4) << 3) && q9Var.m8381() >= 40) {
                        int m83802 = q9Var.m8380(6);
                        q9Var.m8383(2);
                        q9Var.m8383(8);
                        q9Var.m8383(8);
                        q9Var.m8383(16);
                        if (m83802 == 0 || m83802 == 32) {
                            if (q9Var.m8381() >= 16) {
                                int m83803 = q9Var.m8380(2);
                                q9Var.m8383(6);
                                if (m83803 != 2 || q9Var.m8383(40)) {
                                    int m83804 = q9Var.m8380(8);
                                    for (int i17 = 0; i17 < m83804; i17++) {
                                        if (q9Var.m8381() >= 40) {
                                            q9Var.m8383(4);
                                            int m83805 = q9Var.m8380(4);
                                            if (((m83805 != 12 && m83805 != 13 && m83805 != 14) || q9Var.m8383(8)) && q9Var.m8383(32)) {
                                            }
                                        }
                                    }
                                    bArr2 = m8771(q9Var);
                                }
                            }
                        } else if (q9Var.m8381() >= 32) {
                            int m83806 = q9Var.m8380(2);
                            q9Var.m8383(6);
                            if (m83806 != 1) {
                            }
                        }
                        if (bArr2.length != 0) {
                            p9 p9Var = new p9(bArr2);
                            StringBuilder sb3 = new StringBuilder();
                            while (true) {
                                int i18 = p9Var.f11575;
                                byte[] bArr3 = p9Var.f11576;
                                int length3 = bArr3.length;
                                if (i18 < length3) {
                                    if (i18 < length3) {
                                        p9Var.f11575 = i18 + 1;
                                        i2 = bArr3[i18] & 255;
                                    } else {
                                        i2 = -1;
                                    }
                                    if (i2 >= 0) {
                                        if (i2 > 32 && i2 != 127) {
                                            if (i2 < 128) {
                                                int i19 = p9Var.f11572;
                                                if (i19 >= 0) {
                                                    m8132 = p9Var.m8132(i19);
                                                    p9Var.f11572 = -1;
                                                } else {
                                                    m8132 = p9Var.m8132(p9Var.f11573);
                                                }
                                                i4 = i2 - 33;
                                            } else if (i2 >= 161 && i2 <= 255) {
                                                m8132 = p9Var.m8132(p9Var.f11574);
                                                i4 = i2 - 161;
                                            }
                                            m8772(sb3, m8132, i4);
                                        } else if (i2 != 8) {
                                            if (i2 == 25) {
                                                p9Var.f11572 = 2;
                                            } else if (i2 == 27) {
                                                int i20 = 0;
                                                while (true) {
                                                    int i21 = p9Var.f11575;
                                                    if (i21 >= length3) {
                                                        break;
                                                    }
                                                    if (i21 < length3) {
                                                        p9Var.f11575 = i21 + 1;
                                                        i3 = bArr3[i21] & 255;
                                                    } else {
                                                        i3 = -1;
                                                    }
                                                    if (i3 != 48) {
                                                        if (i3 != 49) {
                                                            if (i3 != 59) {
                                                                if (i3 == 110) {
                                                                    p9Var.f11573 = 2;
                                                                } else if (i3 != 111) {
                                                                    switch (i3) {
                                                                        case 41:
                                                                            i20 = 1;
                                                                        case 42:
                                                                            i20 = 2;
                                                                        case 43:
                                                                            i20 = 3;
                                                                        default:
                                                                            switch (i3) {
                                                                                case 54:
                                                                                    break;
                                                                                case 55:
                                                                                    break;
                                                                                case 56:
                                                                                    break;
                                                                                case 57:
                                                                                    break;
                                                                                default:
                                                                                    switch (i3) {
                                                                                        case 64:
                                                                                        case 65:
                                                                                        case 67:
                                                                                        case 68:
                                                                                        case 69:
                                                                                        case 70:
                                                                                        case 71:
                                                                                        case 72:
                                                                                        case 73:
                                                                                        case 75:
                                                                                        case 76:
                                                                                        case 77:
                                                                                        case 78:
                                                                                        case 79:
                                                                                            p9Var.m8131(i20, 4);
                                                                                            break;
                                                                                        case 66:
                                                                                            break;
                                                                                        case 74:
                                                                                            break;
                                                                                        default:
                                                                                            switch (i3) {
                                                                                                case R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                                                                                                    p9Var.f11574 = 3;
                                                                                                    continue;
                                                                                                case R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                                                                                                    p9Var.f11574 = 2;
                                                                                                    continue;
                                                                                                case R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                                                                                                    p9Var.f11574 = 1;
                                                                                                    continue;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                            }
                                                                    }
                                                                } else {
                                                                    p9Var.f11573 = 3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (i2 == 29) {
                                                p9Var.f11572 = 3;
                                            } else if (i2 != 32 && i2 != 127) {
                                                switch (i2) {
                                                    case 10:
                                                    case 11:
                                                    case 12:
                                                    case 13:
                                                        int length4 = sb3.length();
                                                        if (length4 > 0 && sb3.charAt(length4 - 1) != '\n') {
                                                            sb3.append('\n');
                                                            break;
                                                        }
                                                        break;
                                                    case 14:
                                                        p9Var.f11573 = 1;
                                                        break;
                                                    case 15:
                                                        p9Var.f11573 = 0;
                                                        break;
                                                }
                                            } else {
                                                sb3.append((char) 12288);
                                            }
                                        } else if (sb3.length() > 0) {
                                            sb3.deleteCharAt(sb3.length() - 1);
                                        }
                                    }
                                }
                            }
                            str = sb3.toString();
                        }
                        sb2 = str;
                    }
                }
                bArr2 = new byte[0];
                if (bArr2.length != 0) {
                }
                sb2 = str;
            }
            String m10391 = zj2.m10391(sb2);
            if (!m10391.isEmpty()) {
                return Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        return Collections.EMPTY_LIST;
    }
}
