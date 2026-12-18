package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nv {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final SparseIntArray f10379;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f10380;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f10381;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f10382;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f10383;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f10384;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f10385;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f10386;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f10387;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f10388;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f10389;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f10390;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f10391;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f10392;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f10393;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10379 = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7575(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9304);
        this.f10392 = true;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            switch (f10379.get(index)) {
                case 1:
                    this.f10391 = obtainStyledAttributes.getFloat(index, this.f10391);
                    break;
                case 2:
                    this.f10393 = obtainStyledAttributes.getFloat(index, this.f10393);
                    break;
                case 3:
                    this.f10386 = obtainStyledAttributes.getFloat(index, this.f10386);
                    break;
                case 4:
                    this.f10384 = obtainStyledAttributes.getFloat(index, this.f10384);
                    break;
                case 5:
                    this.f10385 = obtainStyledAttributes.getFloat(index, this.f10385);
                    break;
                case 6:
                    this.f10389 = obtainStyledAttributes.getDimension(index, this.f10389);
                    break;
                case 7:
                    this.f10390 = obtainStyledAttributes.getDimension(index, this.f10390);
                    break;
                case 8:
                    this.f10388 = obtainStyledAttributes.getDimension(index, this.f10388);
                    break;
                case 9:
                    this.f10382 = obtainStyledAttributes.getDimension(index, this.f10382);
                    break;
                case 10:
                    this.f10383 = obtainStyledAttributes.getDimension(index, this.f10383);
                    break;
                case 11:
                    this.f10380 = true;
                    this.f10381 = obtainStyledAttributes.getDimension(index, this.f10381);
                    break;
                case 12:
                    this.f10387 = androidx.constraintlayout.widget.e.m2213(obtainStyledAttributes, index, this.f10387);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7576(nv nvVar) {
        this.f10392 = nvVar.f10392;
        this.f10391 = nvVar.f10391;
        this.f10393 = nvVar.f10393;
        this.f10386 = nvVar.f10386;
        this.f10384 = nvVar.f10384;
        this.f10385 = nvVar.f10385;
        this.f10389 = nvVar.f10389;
        this.f10390 = nvVar.f10390;
        this.f10387 = nvVar.f10387;
        this.f10388 = nvVar.f10388;
        this.f10382 = nvVar.f10382;
        this.f10383 = nvVar.f10383;
        this.f10380 = nvVar.f10380;
        this.f10381 = nvVar.f10381;
    }
}
