package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import i.m02;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CircularFlow extends VirtualLayout {

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static int f648;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static float f649;
    public int O;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public Float f650;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Integer f651;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public String f652;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public String f653;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public ConstraintLayout f654;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int[] f655;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f656;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f657;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float[] f658;

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.f656 = 0;
        while (true) {
            int indexOf = str.indexOf(44, i2);
            if (indexOf == -1) {
                m2129(str.substring(i2).trim());
                return;
            } else {
                m2129(str.substring(i2, indexOf).trim());
                i2 = indexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i2 = 0;
        this.O = 0;
        while (true) {
            int indexOf = str.indexOf(44, i2);
            if (indexOf == -1) {
                m2131(str.substring(i2).trim());
                return;
            } else {
                m2131(str.substring(i2, indexOf).trim());
                i2 = indexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f658, this.f656);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f655, this.O);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f652;
        if (str != null) {
            this.f658 = new float[1];
            setAngles(str);
        }
        String str2 = this.f653;
        if (str2 != null) {
            this.f655 = new int[1];
            setRadius(str2);
        }
        Float f = this.f650;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.f651;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        HashMap hashMap = this.f876;
        this.f654 = (ConstraintLayout) getParent();
        for (int i2 = 0; i2 < this.f872; i2++) {
            View viewById = this.f654.getViewById(this.f871[i2]);
            if (viewById != null) {
                int i3 = f648;
                float f2 = f649;
                int[] iArr = this.f655;
                if (iArr == null || i2 >= iArr.length) {
                    Integer num2 = this.f651;
                    if (num2 == null || num2.intValue() == -1) {
                    } else {
                        this.O++;
                        if (this.f655 == null) {
                            this.f655 = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f655 = radius;
                        radius[this.O - 1] = i3;
                    }
                } else {
                    i3 = iArr[i2];
                }
                float[] fArr = this.f658;
                if (fArr == null || i2 >= fArr.length) {
                    Float f3 = this.f650;
                    if (f3 == null || f3.floatValue() == -1.0f) {
                    } else {
                        this.f656++;
                        if (this.f658 == null) {
                            this.f658 = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f658 = angles;
                        angles[this.f656 - 1] = f2;
                    }
                } else {
                    f2 = fArr[i2];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewById.getLayoutParams();
                layoutParams.f878 = f2;
                layoutParams.f884 = this.f657;
                layoutParams.f877 = i3;
                viewById.setLayoutParams(layoutParams);
            }
        }
        m2192();
    }

    public void setDefaultAngle(float f) {
        f649 = f;
    }

    public void setDefaultRadius(int i2) {
        f648 = i2;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2129(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f874 == null || (fArr = this.f658) == null) {
            return;
        }
        int i2 = this.f656 + 1;
        int length = fArr.length;
        if (i2 > length) {
            fArr = Arrays.copyOf(fArr, length + 1);
            this.f658 = fArr;
        }
        fArr[this.f656] = Integer.parseInt(str);
        this.f656++;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void mo2130(AttributeSet attributeSet) {
        super.mo2130(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 33) {
                    this.f657 = obtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 29) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f652 = string;
                    setAngles(string);
                } else if (index == 32) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f653 = string2;
                    setRadius(string2);
                } else if (index == 30) {
                    float f = obtainStyledAttributes.getFloat(index, f649);
                    this.f650 = Float.valueOf(f);
                    setDefaultAngle(f);
                } else if (index == 31) {
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, f648);
                    this.f651 = Integer.valueOf(dimensionPixelSize);
                    setDefaultRadius(dimensionPixelSize);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2131(String str) {
        int[] iArr;
        Context context = this.f874;
        if (str == null || str.length() == 0 || context == null || (iArr = this.f655) == null) {
            return;
        }
        int i2 = this.O + 1;
        int length = iArr.length;
        if (i2 > length) {
            iArr = Arrays.copyOf(iArr, length + 1);
            this.f655 = iArr;
        }
        iArr[this.O] = (int) (Integer.parseInt(str) * context.getResources().getDisplayMetrics().density);
        this.O++;
    }
}
