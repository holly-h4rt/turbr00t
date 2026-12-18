package i;

import acr.browser.lightning.view.Barcode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fi2 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final Pattern f5614 = Pattern.compile("^\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,3})\\s*,\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,2})\\s*:\\s*(\\d{1,3})\\s*,\\s*(.*)$");

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m5393(Matcher matcher, int i2) {
        long m8526 = qe3.m8526(-1L, matcher.group(i2));
        long m85262 = qe3.m8526(-1L, matcher.group(i2 + 1));
        long m85263 = qe3.m8526(-1L, matcher.group(i2 + 2));
        String trim = matcher.group(i2 + 3).trim();
        long m85264 = qe3.m8526(-1L, trim);
        if (m8526 < 0 || m85262 < 0 || m85263 < 0 || m85264 < 0 || m85262 > 59 || m85263 > 59) {
            return -1L;
        }
        if (trim.length() >= 3) {
            if (m85264 > 999) {
                return -1L;
            }
        } else {
            if (m85264 > 99) {
                return -1L;
            }
            m85264 *= 10;
        }
        return (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m85264;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m5394(byte[] bArr, int i2, double d) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        int i6 = bArr[i2 + 3] & 255;
        int max = Math.max(1, (int) Math.round(d));
        if (i3 > 23 || i4 > 59 || i5 > 59 || i6 >= max) {
            return -1L;
        }
        return (long) (((i6 / d) * 1000.0d) + (i5 * 1000) + (i4 * 60000) + (i3 * 3600000));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        double d;
        int i2;
        long j;
        StringBuilder sb;
        int i3;
        long j2;
        String trim;
        int i4;
        long j3;
        long j4;
        int i5;
        char c;
        String trim2;
        String group;
        byte[] bArr2 = bArr;
        ArrayList arrayList = new ArrayList();
        int length = bArr2.length;
        for (String str : qe3.m8530(qe3.m8484(bArr2, 0, length)).split("\r?\n")) {
            String trim3 = str.trim();
            if (!trim3.isEmpty() && !trim3.startsWith("$") && !trim3.startsWith("//")) {
                Matcher matcher = f5614.matcher(trim3);
                if (matcher.matches()) {
                    long m5393 = m5393(matcher, 1);
                    long m53932 = m5393(matcher, 5);
                    if (qe3.m8503(m5393, m53932) && (group = matcher.group(9)) != null && !group.trim().isEmpty()) {
                        String trim4 = group.replace("|", "\n").replace("^", "").trim();
                        if (!trim4.isEmpty()) {
                            arrayList.add(new cj0(m5393, m53932, Collections.singletonList(new ry(zj2.m10391(trim4), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            if (length >= 1152) {
                try {
                    trim2 = new String(bArr2, 3, 8, StandardCharsets.US_ASCII).trim();
                } catch (Exception unused) {
                }
                if (trim2.startsWith("STL30")) {
                    d = 30.0d;
                    i2 = (length - 1024) / 128;
                    j = 0;
                    sb = null;
                    i3 = 0;
                    j2 = 0;
                    while (i3 < i2) {
                        int i6 = i3 << 7;
                        int i7 = i6 + Barcode.UPC_E;
                        int i8 = bArr2[i6 + 1027] & 255;
                        if (i8 == 254) {
                            i4 = length;
                        } else {
                            i4 = length;
                            if ((bArr2[i6 + 1039] & 255) != 1) {
                                long m5394 = m5394(bArr2, i6 + 1029, d);
                                long m53942 = m5394(bArr2, i6 + 1033, d);
                                byte[] bArr3 = new byte[R.styleable.AppCompatTheme_toolbarNavigationButtonStyle];
                                System.arraycopy(bArr2, i6 + 1040, bArr3, 0, Math.min(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, (i4 - i7) - 16));
                                StringBuilder sb2 = new StringBuilder();
                                for (int i9 = 0; i9 < 112 && (i5 = bArr3[i9] & 255) != 143; i9++) {
                                    if (i5 != 138) {
                                        c = (i5 >= 32 && (i5 < 128 || i5 >= 160)) ? (char) i5 : '\n';
                                    }
                                    sb2.append(c);
                                }
                                String trim5 = sb2.toString().trim();
                                if (i8 == 255 || i8 == 0) {
                                    if (sb != null) {
                                        if (!trim5.isEmpty()) {
                                            sb.append('\n');
                                            sb.append(trim5);
                                        }
                                        trim5 = sb.toString();
                                        j3 = j2;
                                        j4 = j;
                                        sb = null;
                                    } else {
                                        j3 = m5394;
                                        j4 = m53942;
                                    }
                                    if (!trim5.trim().isEmpty() && qe3.m8503(j3, j4)) {
                                        arrayList.add(new cj0(j3, j4, Collections.singletonList(new ry(zj2.m10391(trim5), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                                    }
                                } else {
                                    if (sb == null) {
                                        sb = new StringBuilder();
                                        j2 = m5394;
                                        j = m53942;
                                    }
                                    if (!trim5.isEmpty()) {
                                        if (sb.length() > 0) {
                                            sb.append('\n');
                                        }
                                        sb.append(trim5);
                                    }
                                }
                            }
                        }
                        i3++;
                        bArr2 = bArr;
                        length = i4;
                    }
                    if (sb != null && sb.length() > 0) {
                        trim = sb.toString().trim();
                        if (!trim.isEmpty() && qe3.m8503(j2, j)) {
                            arrayList.add(new cj0(j2, j, Collections.singletonList(new ry(zj2.m10391(trim), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                        }
                    }
                } else {
                    trim2.startsWith("STL25");
                    d = 25.0d;
                    i2 = (length - 1024) / 128;
                    j = 0;
                    sb = null;
                    i3 = 0;
                    j2 = 0;
                    while (i3 < i2) {
                    }
                    if (sb != null) {
                        trim = sb.toString().trim();
                        if (!trim.isEmpty()) {
                            arrayList.add(new cj0(j2, j, Collections.singletonList(new ry(zj2.m10391(trim), null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
