package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rd0 implements zj2, gl1, v91 {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final int[] f12873 = {21, 2, 73, 94, 100, R.styleable.AppCompatTheme_tooltipFrameBackground, 56, 47, 208, 199, 140, 155, 161, 182, 253, 234};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f12874;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f12875;

    public rd0() {
        this.f12875 = new String[25];
    }

    public rd0(DownloadInfo downloadInfo, boolean z) {
        this.f12875 = downloadInfo;
        this.f12874 = z;
    }

    public rd0(p12 p12Var, boolean z) {
        this(p12Var);
        this.f12874 = z;
    }

    public /* synthetic */ rd0(Object obj) {
        this.f12875 = obj;
    }

    public /* synthetic */ rd0(Object obj, boolean z) {
        this.f12874 = z;
        this.f12875 = obj;
    }

    public rd0(AtomicBoolean atomicBoolean) {
        this.f12875 = atomicBoolean;
        this.f12874 = false;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m8825(int i2, byte[] bArr) {
        int i3;
        int[] iArr;
        if (i2 < 0 || (i3 = i2 + 1) >= bArr.length) {
            return -1;
        }
        int i4 = bArr[i2] & 255;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            iArr = f12873;
            if (i6 >= 16) {
                i6 = -1;
                break;
            }
            if (Integer.bitCount(iArr[i6] ^ i4) <= 1) {
                break;
            }
            i6++;
        }
        int i7 = bArr[i3] & 255;
        while (true) {
            if (i5 >= 16) {
                i5 = -1;
                break;
            }
            if (Integer.bitCount(iArr[i5] ^ i7) <= 1) {
                break;
            }
            i5++;
        }
        if (i6 < 0 || i5 < 0) {
            return -1;
        }
        return (i5 << 4) | i6;
    }

    @Override // i.gl1
    public void onCloseMenu(tk1 tk1Var, boolean z) {
        qq2 qq2Var = (qq2) this.f12875;
        if (this.f12874) {
            return;
        }
        this.f12874 = true;
        qq2Var.f12435.dismissPopupMenus();
        qq2Var.f12434.onPanelClosed(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        this.f12874 = false;
    }

    @Override // i.gl1
    public boolean onOpenSubMenu(tk1 tk1Var) {
        ((qq2) this.f12875).f12434.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, tk1Var);
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:87:0x0114. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019c A[LOOP:6: B:138:0x019c->B:140:0x01ab, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x016e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List mo3977(byte[] bArr) {
        int length;
        String str;
        int i2;
        int i3;
        Iterator it;
        int i4;
        String str2;
        char c;
        String trim;
        char c2;
        int i5;
        String[] strArr = (String[]) this.f12875;
        int i6 = 0;
        while (true) {
            length = strArr.length;
            str = null;
            if (i6 >= length) {
                break;
            }
            strArr[i6] = null;
            i6++;
        }
        this.f12874 = false;
        int length2 = bArr.length;
        char c3 = 31;
        byte b = 255;
        int i7 = 3;
        int i8 = 2;
        if (length2 >= 3 && (((i5 = bArr[0] & 255) >= 16 && i5 <= 31) || (i5 >= 153 && i5 <= 155))) {
            int i9 = bArr[1] & 255;
            int i10 = bArr[2] & 255;
            if ((i9 == 2 || i9 == 3 || i9 == 255) && i10 + 3 <= length2) {
                i2 = 1;
                while (true) {
                    i3 = i2 + 2;
                    if (i3 > length2) {
                        int i11 = bArr[i2] & b;
                        int i12 = bArr[i2 + 1] & b;
                        i4 = i3 + i12;
                        if (i4 <= length2) {
                            if ((i11 == i8 || i11 == i7) && i12 == 44) {
                                int i13 = i2 + 4;
                                if (i2 + 46 <= length2) {
                                    byte[] bArr2 = new byte[42];
                                    str2 = str;
                                    int i14 = 0;
                                    while (i14 < 42) {
                                        char c4 = c3;
                                        byte b2 = bArr[i13 + i14];
                                        int i15 = ((b2 & 240) >>> 4) | ((b2 & 15) << 4);
                                        int i16 = ((i15 & 51) << i8) | ((i15 & 204) >>> i8);
                                        bArr2[i14] = (byte) (((i16 & 85) << 1) | ((i16 & 170) >>> 1));
                                        i14++;
                                        c3 = c4;
                                    }
                                    c = c3;
                                    int m8825 = m8825(0, bArr2);
                                    int i17 = m8825 < 0 ? -1 : (m8825 >> 3) & 31;
                                    if (i17 == 0) {
                                        for (int i18 = 0; i18 < length; i18++) {
                                            strArr[i18] = str2;
                                        }
                                        this.f12874 = false;
                                        int m88252 = m8825(0, bArr2);
                                        int m88253 = m8825(i8, bArr2);
                                        int m88254 = m8825(6, bArr2);
                                        int m88255 = m8825(8, bArr2);
                                        if (m88252 >= 0 && m88253 >= 0 && m88254 >= 0 && m88255 >= 0 && m88253 != b) {
                                            this.f12874 = ((m88254 & 64) != 0 || (m88254 & 128) == 0 || (m88255 & 1) == 0) ? false : true;
                                        }
                                    } else if (this.f12874 && i17 > 0 && i17 < 25) {
                                        StringBuilder sb = new StringBuilder();
                                        int i19 = i8;
                                        while (true) {
                                            if (i19 < 42) {
                                                byte b3 = bArr2[i19];
                                                int i20 = (Integer.bitCount(b3 & 255) & 1) == 1 ? b3 & Byte.MAX_VALUE : -1;
                                                if (i20 < 0) {
                                                    trim = "";
                                                } else {
                                                    if (i20 >= 32) {
                                                        c2 = '~';
                                                        if (i20 <= 126) {
                                                            char c5 = '#';
                                                            if (i20 != 35) {
                                                                c5 = '$';
                                                                if (i20 != 36) {
                                                                    c5 = '@';
                                                                    if (i20 != 64) {
                                                                        switch (i20) {
                                                                            case 91:
                                                                                c2 = '[';
                                                                                break;
                                                                            case 92:
                                                                                c2 = '\\';
                                                                                break;
                                                                            case 93:
                                                                                c2 = ']';
                                                                                break;
                                                                            case 94:
                                                                                c2 = '^';
                                                                                break;
                                                                            case 95:
                                                                                c2 = '_';
                                                                                break;
                                                                            case 96:
                                                                                c2 = '`';
                                                                                break;
                                                                            default:
                                                                                switch (i20) {
                                                                                    case R.styleable.AppCompatTheme_windowFixedWidthMinor /* 123 */:
                                                                                        c2 = '{';
                                                                                        break;
                                                                                    case R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                                                                                        c2 = '|';
                                                                                        break;
                                                                                    case R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                                                                                        c2 = '}';
                                                                                        break;
                                                                                    case R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                                                                                        break;
                                                                                    default:
                                                                                        c2 = (char) i20;
                                                                                        break;
                                                                                }
                                                                        }
                                                                        sb.append(c2);
                                                                        i19++;
                                                                    }
                                                                }
                                                            }
                                                            c2 = c5;
                                                            sb.append(c2);
                                                            i19++;
                                                        }
                                                    }
                                                    if (i20 == 10 || i20 == 13) {
                                                        c2 = '\n';
                                                        sb.append(c2);
                                                        i19++;
                                                    } else {
                                                        sb.append(' ');
                                                        i19++;
                                                    }
                                                }
                                            } else {
                                                trim = sb.toString().replace((char) 0, ' ').trim();
                                            }
                                        }
                                        if (!trim.isEmpty()) {
                                            strArr[i17] = trim;
                                        }
                                    }
                                    i2 = i4;
                                    str = str2;
                                    c3 = c;
                                    b = 255;
                                    i7 = 3;
                                    i8 = 2;
                                }
                            }
                            str2 = str;
                            c = c3;
                            i2 = i4;
                            str = str2;
                            c3 = c;
                            b = 255;
                            i7 = 3;
                            i8 = 2;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (int i21 = 1; i21 < length; i21++) {
                    String str3 = strArr[i21];
                    if (str3 != null && !str3.trim().isEmpty()) {
                        arrayList.add(str3.trim());
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                it = arrayList.iterator();
                if (it.hasNext()) {
                    while (true) {
                        sb2.append((CharSequence) it.next());
                        if (it.hasNext()) {
                            sb2.append((CharSequence) "\n");
                        }
                    }
                }
                String m10391 = zj2.m10391(sb2.toString());
                return !m10391.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(new cj0(0L, 2147483647L, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
        }
        i2 = 0;
        while (true) {
            i3 = i2 + 2;
            if (i3 > length2) {
            }
            i2 = i4;
            str = str2;
            c3 = c;
            b = 255;
            i7 = 3;
            i8 = 2;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i21 < length) {
        }
        StringBuilder sb22 = new StringBuilder();
        it = arrayList2.iterator();
        if (it.hasNext()) {
        }
        String m103912 = zj2.m10391(sb22.toString());
        if (!m103912.isEmpty()) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean m8826(int i2, CharSequence charSequence) {
        if (charSequence == null || i2 < 0 || charSequence.length() - i2 < 0) {
            ab2.m3402();
            return false;
        }
        if (((p12) this.f12875) != null) {
            char c = 2;
            for (int i3 = 0; i3 < i2 && c == 2; i3++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                rd0 rd0Var = jm2.f7919;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                c = 2;
                                break;
                        }
                    }
                    c = 0;
                }
                c = 1;
            }
            if (c == 0) {
                return true;
            }
            if (c == 1) {
                return false;
            }
        }
        return m8829();
    }

    @Override // i.v91
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo8827(Object obj) {
        if (((StringPair) obj).getVal() == null) {
            ((AtomicBoolean) this.f12875).set(false);
            this.f12874 = true;
        }
    }

    @Override // i.v91
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean mo8828() {
        return this.f12874;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean m8829() {
        return this.f12874;
    }
}
