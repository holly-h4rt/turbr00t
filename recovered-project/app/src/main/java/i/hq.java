package i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.Editable;
import android.text.Selection;
import android.view.View;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class hq implements jx, fx, is2, d80, ki1, hi1, um0, vm0, tv2, og2, mk2, zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6806;

    public /* synthetic */ hq(int i2) {
        this.f6806 = i2;
    }

    public hq(Resources resources) {
        this.f6806 = 8;
        resources.getClass();
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    private final void m5872(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    private final void m5873(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static List m5874(byte[] bArr, int i2, int i3) {
        long j;
        int m5879;
        int i4;
        int m58792;
        if (i2 >= 0 && i3 <= bArr.length && i2 + 12 <= i3) {
            long m5878 = m5878(i2, bArr);
            long m58782 = m5878(i2 + 5, bArr);
            int i5 = i2 + 11;
            if ((((bArr[i2 + 10] & 255) >> 7) == 0 || ((i4 = i2 + 13) <= i3 && (m58792 = m5879(i5, bArr)) >= 0 && (i5 = i4 + m58792) <= i3)) && i5 < i3) {
                int i6 = i5 + 1;
                int i7 = bArr[i5] & 255;
                if (i7 > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i8 = 0; i8 < i7; i8++) {
                        int i9 = i6 + 4;
                        if (i9 > i3 || (m5879 = m5879(i6 + 2, bArr)) < 0 || (i6 = m5879 + i9) > i3) {
                            break;
                        }
                        int length = sb.length();
                        while (i9 < i6) {
                            int i10 = i9 + 1;
                            if ((bArr[i9] & 255) == 27) {
                                int i11 = i9 + 3;
                                if (i11 > i6) {
                                    break;
                                }
                                int i12 = bArr[i10] & 255;
                                i9 = Math.min((bArr[i9 + 2] & 255) + i11, i6);
                                if (i12 == 1) {
                                    sb.append(m5875(bArr, i11, i9 - i11));
                                } else if (i12 == 10) {
                                    sb.append('\n');
                                }
                            } else {
                                while (i10 < i6 && (bArr[i10] & 255) != 27) {
                                    i10++;
                                }
                                sb.append(m5875(bArr, i9, i10 - i9));
                                i9 = i10;
                            }
                        }
                        if (sb.length() > length && i8 + 1 < i7) {
                            sb.append('\n');
                        }
                    }
                    String m10391 = zj2.m10391(sb.toString().replace("\\N", "\n"));
                    if (!m10391.isEmpty()) {
                        long max = (Math.max(0L, m5878) * 1000) / 90000;
                        if (m58782 > m5878) {
                            long j2 = ((m58782 - m5878) * 1000) / 90000;
                            if (j2 > 0 && j2 <= 86400000) {
                                j = max + j2;
                                return Collections.singletonList(new cj0(max, j, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                            }
                        }
                        j = 2147483647L;
                        return Collections.singletonList(new cj0(max, j, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                    }
                }
            }
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static String m5875(byte[] bArr, int i2, int i3) {
        int i4;
        String str;
        if (i3 <= 0 || i2 < 0 || (i4 = i2 + i3) > bArr.length) {
            return "";
        }
        if ((i3 & 1) == 0) {
            int i5 = i2;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int i8 = i5 + 1;
                if (i8 >= i4) {
                    break;
                }
                i6++;
                if (bArr[i5] == 0 && bArr[i8] != 0) {
                    i7++;
                }
                i5 += 2;
            }
            if (i6 > 0 && (i7 << 1) >= i6) {
                str = new String(bArr, i2, i3, StandardCharsets.UTF_16BE);
                return str.replace((char) 0, ' ');
            }
        }
        str = new String(bArr, i2, i3, StandardCharsets.UTF_8);
        return str.replace((char) 0, ' ');
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final iq m5876(hq hqVar, String str) {
        iq iqVar = new iq(str);
        iq.f7390.put(str, iqVar);
        return iqVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        if (r11 != false) goto L57;
     */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5877(hf0 hf0Var, Editable editable, int i2, int i3, boolean z) {
        int min;
        if (editable == null || i2 < 0 || i3 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int max = Math.max(i2, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                loop0: while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (max == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart >= 0) {
                            char charAt = editable.charAt(selectionStart);
                            if (z2) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt)) {
                                max--;
                            } else {
                                if (Character.isHighSurrogate(charAt)) {
                                    break loop0;
                                }
                                z2 = true;
                            }
                        } else if (!z2) {
                            selectionStart = 0;
                        }
                    }
                    max--;
                }
            }
            selectionStart = -1;
            int max2 = Math.max(i3, 0);
            min = editable.length();
            if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                loop2: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (max2 == 0) {
                            min = selectionEnd;
                            break loop2;
                        }
                        if (selectionEnd < min) {
                            char charAt2 = editable.charAt(selectionEnd);
                            if (z3) {
                                break;
                            }
                            if (!Character.isSurrogate(charAt2)) {
                                max2--;
                                selectionEnd++;
                            } else {
                                if (Character.isLowSurrogate(charAt2)) {
                                    break loop2;
                                }
                                selectionEnd++;
                                z3 = true;
                            }
                        }
                    }
                    max2--;
                    selectionEnd++;
                }
            }
            min = -1;
            if (selectionStart == -1 || min == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i2, 0);
            min = Math.min(selectionEnd + i3, editable.length());
        }
        gw2[] gw2VarArr = (gw2[]) editable.getSpans(selectionStart, min, gw2.class);
        if (gw2VarArr == null || (gw2VarArr.length) <= 0) {
            return false;
        }
        for (gw2 gw2Var : gw2VarArr) {
            int spanStart = editable.getSpanStart(gw2Var);
            int spanEnd = editable.getSpanEnd(gw2Var);
            selectionStart = Math.min(spanStart, selectionStart);
            min = Math.max(spanEnd, min);
        }
        int max3 = Math.max(selectionStart, 0);
        int min2 = Math.min(min, editable.length());
        hf0Var.beginBatchEdit();
        editable.delete(max3, min2);
        hf0Var.endBatchEdit();
        return true;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static long m5878(int i2, byte[] bArr) {
        return (bArr[i2 + 4] & 255) | ((bArr[i2 + 1] & 255) << 24) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 8) | ((bArr[i2] & 1) << 32);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static int m5879(int i2, byte[] bArr) {
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public synchronized iq m5880(String str) {
        iq iqVar;
        str.getClass();
        LinkedHashMap linkedHashMap = iq.f7390;
        iqVar = (iq) linkedHashMap.get(str);
        if (iqVar == null) {
            iqVar = (iq) linkedHashMap.get(jj2.m6307(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : jj2.m6307(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
            if (iqVar == null) {
                iqVar = new iq(str);
            }
            linkedHashMap.put(str, iqVar);
        }
        return iqVar;
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public List mo3977(byte[] bArr) {
        int length;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int i3 = i2 + 3;
            length = bArr.length;
            if (i3 > length) {
                break;
            }
            int i4 = bArr[i2] & 255;
            int m5879 = m5879(i2 + 1, bArr);
            int i5 = i3 + m5879;
            if (m5879 < 0 || i5 > length) {
                break;
            }
            if (i4 == 130) {
                arrayList.addAll(m5874(bArr, i3, i5));
            }
            i2 = i5;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        if (length >= 3) {
            int i6 = bArr[0] & 255;
            int m58792 = m5879(1, bArr);
            if ((i6 == 129 || i6 == 130) && m58792 <= length - 3) {
                return Collections.EMPTY_LIST;
            }
        }
        return m5874(bArr, 0, length);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Signature[] mo5881(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // i.mk2
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public nk2 mo5882(kh0 kh0Var) {
        return new gq0((Context) kh0Var.f8433, (String) kh0Var.f8430, (gb) kh0Var.f8429, kh0Var.f8432, kh0Var.f8431);
    }

    @Override // i.zj2
    /* renamed from: ۦۖۡ */
    public void mo3978() {
    }

    @Override // i.fx
    /* renamed from: ۦۖۦ */
    public void mo5352(tw0 tw0Var, List list) {
        tw0Var.getClass();
    }

    @Override // i.tv2
    /* renamed from: ۦۖۧ */
    public Object mo3847(float f, Number number, Number number2) {
        float floatValue = number.floatValue();
        return Float.valueOf(((number2.floatValue() - floatValue) * f) + floatValue);
    }

    @Override // i.d80
    /* renamed from: ۦۖۨ */
    public List mo4783(String str) {
        str.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return ja.m6218(allByName);
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    @Override // i.fx
    /* renamed from: ۦۖ۫ */
    public List mo5353(tw0 tw0Var) {
        tw0Var.getClass();
        return xf0.f16260;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return false;
    }
}
