package i;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mf0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f9597;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Object f9598;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f9599;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f9601;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f9602;

    public mf0(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.f9597 = arrayList;
        this.f9601 = 16;
        this.f9600 = 12544;
        this.f9602 = -1;
        ArrayList arrayList2 = new ArrayList();
        this.f9598 = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            jk.m6316("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(au1.f2851);
        this.f9599 = bitmap;
        arrayList.add(zl2.f17408);
        arrayList.add(zl2.f17406);
        arrayList.add(zl2.f17407);
        arrayList.add(zl2.f17410);
        arrayList.add(zl2.f17411);
        arrayList.add(zl2.f17409);
    }

    public mf0(ul1 ul1Var) {
        this.f9601 = 1;
        this.f9599 = ul1Var;
        this.f9597 = ul1Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m7215() {
        this.f9601 = 1;
        this.f9597 = (ul1) this.f9599;
        this.f9602 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public au1 m7216() {
        int max;
        double d;
        ArrayList arrayList;
        float f;
        ArrayList arrayList2 = (ArrayList) this.f9598;
        Bitmap bitmap = (Bitmap) this.f9599;
        if (bitmap == null) {
            throw new AssertionError();
        }
        int i2 = this.f9602;
        int i3 = this.f9600;
        if (i3 > 0) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            if (height > i3) {
                d = Math.sqrt(i3 / height);
            }
            d = -1.0d;
        } else {
            if (i2 > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i2) {
                d = i2 / max;
            }
            d = -1.0d;
        }
        int i4 = 0;
        Bitmap createScaledBitmap = d <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d), (int) Math.ceil(bitmap.getHeight() * d), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        rr rrVar = new rr(iArr, this.f9601, arrayList2.isEmpty() ? null : (wt1[]) arrayList2.toArray(new wt1[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) rrVar.f13007;
        ArrayList arrayList4 = (ArrayList) this.f9597;
        au1 au1Var = new au1(arrayList4, arrayList3);
        int size = arrayList4.size();
        int i5 = 0;
        while (true) {
            SparseBooleanArray sparseBooleanArray = au1Var.f2853;
            if (i5 >= size) {
                sparseBooleanArray.clear();
                return au1Var;
            }
            zl2 zl2Var = (zl2) arrayList4.get(i5);
            float[] fArr = zl2Var.f17414;
            float[] fArr2 = zl2Var.f17413;
            int length = fArr.length;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i6 = i4; i6 < length; i6++) {
                float f4 = fArr[i6];
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                for (int i7 = i4; i7 < length; i7++) {
                    float f5 = fArr[i7];
                    if (f5 > 0.0f) {
                        fArr[i7] = f5 / f3;
                    }
                }
            }
            List list = au1Var.f2855;
            int size2 = list.size();
            int i8 = i4;
            float f6 = 0.0f;
            zt1 zt1Var = null;
            while (i8 < size2) {
                int i9 = i4;
                zt1 zt1Var2 = (zt1) list.get(i8);
                float[] m10424 = zt1Var2.m10424();
                float f7 = m10424[1];
                float[] fArr3 = zl2Var.f17412;
                if (f7 >= fArr2[i9] && f7 <= fArr2[2]) {
                    float f8 = m10424[2];
                    if (f8 >= fArr3[i9] && f8 <= fArr3[2]) {
                        f = f2;
                        if (sparseBooleanArray.get(zt1Var2.f17478)) {
                            arrayList = arrayList4;
                        } else {
                            float[] m104242 = zt1Var2.m10424();
                            zt1 zt1Var3 = au1Var.f2852;
                            int i10 = zt1Var3 != null ? zt1Var3.f17476 : 1;
                            arrayList = arrayList4;
                            float[] fArr4 = zl2Var.f17414;
                            float f9 = fArr4[i9];
                            float abs = f9 > f ? (1.0f - Math.abs(m104242[1] - fArr2[1])) * f9 : f;
                            float f10 = fArr4[1];
                            float abs2 = f10 > f ? (1.0f - Math.abs(m104242[2] - fArr3[1])) * f10 : f;
                            float f11 = fArr4[2];
                            float f12 = abs + abs2 + (f11 > f ? (zt1Var2.f17476 / i10) * f11 : f);
                            if (zt1Var == null || f12 > f6) {
                                zt1Var = zt1Var2;
                                f6 = f12;
                            }
                        }
                        i8++;
                        f2 = f;
                        i4 = i9;
                        arrayList4 = arrayList;
                    }
                }
                arrayList = arrayList4;
                f = f2;
                i8++;
                f2 = f;
                i4 = i9;
                arrayList4 = arrayList;
            }
            ArrayList arrayList5 = arrayList4;
            int i11 = i4;
            if (zt1Var != null) {
                sparseBooleanArray.append(zt1Var.f17478, true);
            }
            au1Var.f2856.put(zl2Var, zt1Var);
            i5++;
            i4 = i11;
            arrayList4 = arrayList5;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean m7217() {
        sl1 m5452 = ((ul1) this.f9597).f14744.m5452();
        int m3971 = m5452.m3971(6);
        return !(m3971 == 0 || ((ByteBuffer) m5452.f3721).get(m3971 + m5452.f3719) == 0) || this.f9600 == 65039;
    }
}
