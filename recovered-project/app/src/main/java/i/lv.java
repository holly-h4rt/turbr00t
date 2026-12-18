package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lv {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final SparseIntArray f9154;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f9155;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f9156;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f9157;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f9158;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f9159;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f9160;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f9161;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f9162;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f9163;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f9164;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9165;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f9166;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f9167;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9154 = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6916(Context context, AttributeSet attributeSet) {
        int integer;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9284);
        this.f9166 = true;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            switch (f9154.get(index)) {
                case 1:
                    this.f9164 = obtainStyledAttributes.getFloat(index, this.f9164);
                    break;
                case 2:
                    this.f9158 = obtainStyledAttributes.getInt(index, this.f9158);
                    break;
                case 3:
                    this.f9160 = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : ne0.f10218[obtainStyledAttributes.getInteger(index, 0)];
                    break;
                case 4:
                    this.f9159 = obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f9165 = androidx.constraintlayout.widget.e.m2213(obtainStyledAttributes, index, this.f9165);
                    break;
                case 6:
                    this.f9167 = obtainStyledAttributes.getInteger(index, this.f9167);
                    break;
                case 7:
                    this.f9163 = obtainStyledAttributes.getFloat(index, this.f9163);
                    break;
                case 8:
                    this.f9162 = obtainStyledAttributes.getInteger(index, this.f9162);
                    break;
                case 9:
                    this.f9161 = obtainStyledAttributes.getFloat(index, this.f9161);
                    break;
                case 10:
                    int i3 = obtainStyledAttributes.peekValue(index).type;
                    if (i3 == 1) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        this.f9155 = resourceId;
                        if (resourceId == -1) {
                            break;
                        }
                        integer = -2;
                    } else if (i3 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f9156 = string;
                        if (string.indexOf("/") <= 0) {
                            this.f9157 = -1;
                            break;
                        } else {
                            this.f9155 = obtainStyledAttributes.getResourceId(index, -1);
                            integer = -2;
                        }
                    } else {
                        integer = obtainStyledAttributes.getInteger(index, this.f9155);
                    }
                    this.f9157 = integer;
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6917(lv lvVar) {
        this.f9166 = lvVar.f9166;
        this.f9165 = lvVar.f9165;
        this.f9160 = lvVar.f9160;
        this.f9158 = lvVar.f9158;
        this.f9159 = lvVar.f9159;
        this.f9164 = lvVar.f9164;
        this.f9163 = lvVar.f9163;
    }
}
