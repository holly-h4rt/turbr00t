package i;

import acr.browser.lightning.view.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m62 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final AtomicInteger f9446 = new AtomicInteger(1);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ConcurrentHashMap f9447;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int[] f9448;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f9449;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f9450;

    public m62(ArrayList arrayList, ArrayList arrayList2, xw0 xw0Var) {
        int i2;
        int i3;
        ArrayList arrayList3 = arrayList;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f9447 = concurrentHashMap;
        this.f9449 = arrayList3;
        concurrentHashMap.clear();
        int max = Math.max(m7174(arrayList3.size() << 1), Barcode.QR_CODE);
        int i4 = max - 1;
        lg0 lg0Var = new lg0(arrayList3.size(), 1);
        Iterator it = arrayList3.iterator();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            if (xw0Var.isCancelled()) {
                lg0Var.m6767();
                this.f9448 = new int[i5];
                this.f9450 = new int[i5];
                return;
            }
            b01 b01Var = (b01) it.next();
            if (b01Var.mo3575()) {
                arrayList2.add(b01Var);
                it.remove();
                i3 = max;
            } else {
                int[][] mo3577 = b01Var.mo3577();
                int length = mo3577.length;
                i6 += length;
                for (int i8 = i5; i8 < length; i8++) {
                    int[] iArr = mo3577[i8];
                    int length2 = iArr.length;
                    i7 += length2;
                    int i9 = 0;
                    while (i9 < length2) {
                        lg0Var.m6768((iArr[i9] % max) + i4);
                        i9++;
                        max = max;
                    }
                }
                i3 = max;
                b01Var.mo3576();
            }
            max = i3;
            i5 = 0;
        }
        int i10 = max;
        char c = 2;
        int max2 = Math.max(2, m7174(i6));
        int i11 = max2 - 1;
        int[] iArr2 = new int[max2];
        int i12 = 0;
        for (int i13 = 0; i13 < arrayList3.size(); i13++) {
            b01 b01Var2 = (b01) arrayList3.get(i13);
            int[][] mo35772 = b01Var2.mo3577();
            int length3 = mo35772.length;
            int i14 = 0;
            while (i14 < length3) {
                int[] iArr3 = mo35772[i14];
                char c2 = c;
                int length4 = iArr3.length;
                int i15 = i4;
                int i16 = i11;
                int i17 = i7 + 1;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (i18 >= length4) {
                        i2 = 1;
                        break;
                    }
                    int i20 = iArr3[i18];
                    int i21 = length4;
                    int m6766 = lg0Var.m6766((i20 % i10) + i15);
                    if (m6766 < i17) {
                        i2 = 1;
                        i19 = i20;
                        if (m6766 == 1) {
                            break;
                        }
                    } else {
                        m6766 = i17;
                    }
                    i18++;
                    i17 = m6766;
                    length4 = i21;
                }
                int i22 = i19 & i16;
                iArr2[i22] = iArr2[i22] + i2;
                i12++;
                i14++;
                c = c2;
                i11 = i16;
                i4 = i15;
            }
            b01Var2.mo3576();
        }
        int i23 = i4;
        int i24 = i11;
        this.f9450 = new int[max2];
        this.f9448 = new int[i12 << 1];
        int i25 = 0;
        for (int i26 = 0; i26 < max2; i26++) {
            this.f9450[i26] = i25;
            int i27 = iArr2[i26];
            iArr2[i26] = i25;
            i25 += i27 << 1;
        }
        int i28 = 0;
        while (i28 < arrayList3.size()) {
            b01 b01Var3 = (b01) arrayList3.get(i28);
            for (int[] iArr4 : b01Var3.mo3577()) {
                int i29 = i7 + 1;
                int length5 = iArr4.length;
                int i30 = 0;
                int i31 = 0;
                while (true) {
                    if (i30 < length5) {
                        int i32 = iArr4[i30];
                        int m67662 = lg0Var.m6766((i32 % i10) + i23);
                        if (m67662 < i29) {
                            if (m67662 == 1) {
                                i31 = i32;
                                break;
                            } else {
                                i29 = m67662;
                                i31 = i32;
                            }
                        }
                        i30++;
                    }
                }
                int i33 = i31 & i24;
                int i34 = iArr2[i33];
                int[] iArr5 = this.f9448;
                iArr5[i34] = i31;
                iArr5[i34 + 1] = i28;
                iArr2[i33] = i34 + 2;
            }
            b01Var3.mo3576();
            i28++;
            arrayList3 = arrayList;
        }
        lg0Var.m6767();
    }

    public m62(ArrayList arrayList, int[] iArr, int[] iArr2) {
        this.f9447 = new ConcurrentHashMap();
        this.f9449 = arrayList;
        this.f9448 = iArr;
        this.f9450 = iArr2;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m7174(int i2) {
        int i3 = i2 - 1;
        int i4 = i3 | (i3 >> 1);
        int i5 = i4 | (i4 >> 2);
        int i6 = i5 | (i5 >> 4);
        int i7 = i6 | (i6 >> 8);
        return (i7 | (i7 >> 16)) + 1;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static m62 m7175(gb gbVar, i62 i62Var) {
        ArrayList arrayList;
        int m5514 = gbVar.m5514();
        if ((m5514 & 1) == 1) {
            int m5510 = gbVar.m5510();
            arrayList = new ArrayList(m5510);
            for (int i2 = 0; i2 < m5510; i2++) {
                arrayList.add(i62Var.mo3538(gbVar));
            }
        } else {
            arrayList = new ArrayList(0);
        }
        return new m62(arrayList, (m5514 & 2) == 2 ? gbVar.m5513() : new int[0], (m5514 & 4) == 4 ? gbVar.m5513() : new int[0]);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7176(int[] iArr, int i2, int i3, l62 l62Var) {
        m62 m62Var;
        int i4;
        l62 l62Var2;
        int i5;
        int m7179;
        int incrementAndGet = f9446.incrementAndGet();
        int i6 = iArr[i2];
        int i7 = i6 | i3;
        int i8 = 0;
        int i9 = i7;
        while (i8 < iArr.length) {
            if (i8 == i2) {
                m62Var = this;
                i4 = i3;
                l62Var2 = l62Var;
                m7179 = m62Var.m7179(i4, incrementAndGet, i4, m62Var.m7179(iArr[i8], incrementAndGet, i6, i9, i6, i4, l62Var2), i6, i4, l62Var2);
                i5 = i7;
            } else {
                m62Var = this;
                i4 = i3;
                l62Var2 = l62Var;
                i5 = i7;
                m7179 = m62Var.m7179(iArr[i8], incrementAndGet, i5, i9, i6, i4, l62Var2);
            }
            i9 = m7179;
            if (i9 == 0) {
                return;
            }
            i8++;
            this = m62Var;
            i7 = i5;
            i3 = i4;
            l62Var = l62Var2;
        }
        this.m7179(0, incrementAndGet, i7, i9, i6, i3, l62Var);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m7177(int[] iArr, j62 j62Var) {
        int incrementAndGet = f9446.incrementAndGet();
        for (int i2 : iArr) {
            if (!m7178(i2, incrementAndGet, j62Var)) {
                return;
            }
        }
        m7178(0, incrementAndGet, j62Var);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m7178(int i2, int i3, j62 j62Var) {
        k62 m7181 = m7181(i2);
        if (m7181 != null && k62.f8224.getAndSet(m7181, i3) != i3) {
            Iterator it = m7181.f8226.iterator();
            while (it.hasNext()) {
                if (!j62Var.mo4981((b01) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m7179(int i2, int i3, int i4, int i5, int i6, int i7, l62 l62Var) {
        k62 m7181;
        int i8 = i4 & i5;
        if (i8 != 0 && (m7181 = m7181(i2)) != null) {
            if ((i8 & i6) != 0 && k62.f8224.getAndSet(m7181, i3) == i3) {
                i8 &= ~i6;
            }
            if ((i8 & i7) != 0 && k62.f8223.getAndSet(m7181, i3) == i3) {
                i8 &= ~i7;
            }
            if (i8 != 0) {
                Iterator it = m7181.f8226.iterator();
                while (it.hasNext()) {
                    i5 &= l62Var.mo4872((b01) it.next(), i8 & i5);
                    if ((i8 & i5) == 0) {
                        break;
                    }
                }
            }
        }
        return i5;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7180() {
        ArrayList arrayList = this.f9449;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f9448 = null;
        this.f9450 = null;
        this.f9447.clear();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final k62 m7181(int i2) {
        Integer valueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = this.f9447;
        k62 k62Var = (k62) concurrentHashMap.get(valueOf);
        if (k62Var != null) {
            return k62Var;
        }
        int[] iArr = this.f9450;
        int length = iArr.length;
        int i3 = length - 1;
        int i4 = i3 & i2;
        int i5 = (i4 >= length || i4 < 0) ? -1 : iArr[i4];
        if (i5 != Integer.MAX_VALUE && i5 != -1) {
            int length2 = i4 == i3 ? this.f9448.length : iArr[i4 + 1];
            ArrayList arrayList = length2 > i5 ? new ArrayList((length2 - i5) / 2) : new ArrayList();
            while (i5 < length2) {
                int[] iArr2 = this.f9448;
                if (iArr2[i5] == i2) {
                    arrayList.add((b01) this.f9449.get(iArr2[i5 + 1]));
                }
                i5 += 2;
            }
            if (arrayList.size() != 0) {
                k62 k62Var2 = new k62(arrayList);
                k62 k62Var3 = (k62) concurrentHashMap.putIfAbsent(Integer.valueOf(i2), k62Var2);
                return k62Var3 != null ? k62Var3 : k62Var2;
            }
        }
        return null;
    }
}
