package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mv {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f9855;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f9856;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9857;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f9858;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f9859;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7323(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9310);
        this.f9858 = true;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 1) {
                this.f9856 = obtainStyledAttributes.getFloat(index, this.f9856);
            } else if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f9857);
                this.f9857 = i3;
                this.f9857 = androidx.constraintlayout.widget.e.f988[i3];
            } else if (index == 4) {
                this.f9859 = obtainStyledAttributes.getInt(index, this.f9859);
            } else if (index == 3) {
                this.f9855 = obtainStyledAttributes.getFloat(index, this.f9855);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
