package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fs2 {
    public final float O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f5740;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final MotionLayout f5741;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final float f5742;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f5745;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f5746;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f5747;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f5749;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f5750;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f5751;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f5752;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean f5753;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f5754;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f5755;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f5756;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f5757;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f5758;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final int f5759;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f5760;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final float f5761;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final float f5762;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final float f5763;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int f5764;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final float f5765;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final float f5766;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final float f5767;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean f5768;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final float[][] f5739 = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final float[][] f5738 = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f5743 = false;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final float[] f5744 = new float[2];

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int[] f5748 = new int[2];

    public fs2(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f5757 = 0;
        this.f5756 = 0;
        this.f5758 = 0;
        this.f5751 = -1;
        this.f5749 = -1;
        this.f5750 = -1;
        this.f5754 = 0.5f;
        this.f5755 = 0.5f;
        this.f5752 = -1;
        this.f5753 = false;
        this.f5745 = 0.0f;
        this.f5746 = 1.0f;
        this.f5742 = 4.0f;
        this.f5767 = 1.2f;
        this.f5768 = true;
        this.f5762 = 1.0f;
        this.f5760 = 0;
        this.f5761 = 10.0f;
        this.f5765 = 10.0f;
        this.f5766 = 1.0f;
        this.f5763 = Float.NaN;
        this.O = Float.NaN;
        this.f5764 = 0;
        this.f5759 = 0;
        this.f5741 = motionLayout;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9313);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 16) {
                this.f5751 = obtainStyledAttributes.getResourceId(index, this.f5751);
            } else if (index == 17) {
                int i3 = obtainStyledAttributes.getInt(index, this.f5757);
                this.f5757 = i3;
                float[] fArr = f5739[i3];
                this.f5755 = fArr[0];
                this.f5754 = fArr[1];
            } else if (index == 1) {
                int i4 = obtainStyledAttributes.getInt(index, this.f5756);
                this.f5756 = i4;
                if (i4 < 6) {
                    float[] fArr2 = f5738[i4];
                    this.f5745 = fArr2[0];
                    this.f5746 = fArr2[1];
                } else {
                    this.f5746 = Float.NaN;
                    this.f5745 = Float.NaN;
                    this.f5753 = true;
                }
            } else if (index == 6) {
                this.f5742 = obtainStyledAttributes.getFloat(index, this.f5742);
            } else if (index == 5) {
                this.f5767 = obtainStyledAttributes.getFloat(index, this.f5767);
            } else if (index == 7) {
                this.f5768 = obtainStyledAttributes.getBoolean(index, this.f5768);
            } else if (index == 2) {
                this.f5762 = obtainStyledAttributes.getFloat(index, this.f5762);
            } else if (index == 3) {
                this.f5761 = obtainStyledAttributes.getFloat(index, this.f5761);
            } else if (index == 18) {
                this.f5749 = obtainStyledAttributes.getResourceId(index, this.f5749);
            } else if (index == 9) {
                this.f5758 = obtainStyledAttributes.getInt(index, this.f5758);
            } else if (index == 8) {
                this.f5760 = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f5750 = obtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f5752 = obtainStyledAttributes.getResourceId(index, this.f5752);
            } else if (index == 12) {
                this.f5765 = obtainStyledAttributes.getFloat(index, this.f5765);
            } else if (index == 13) {
                this.f5766 = obtainStyledAttributes.getFloat(index, this.f5766);
            } else if (index == 14) {
                this.f5763 = obtainStyledAttributes.getFloat(index, this.f5763);
            } else if (index == 15) {
                this.O = obtainStyledAttributes.getFloat(index, this.O);
            } else if (index == 11) {
                this.f5764 = obtainStyledAttributes.getInt(index, this.f5764);
            } else if (index == 0) {
                this.f5759 = obtainStyledAttributes.getInt(index, this.f5759);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final String toString() {
        if (Float.isNaN(this.f5745)) {
            return "rotation";
        }
        return this.f5745 + " , " + this.f5746;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final RectF m5441(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i2 = this.f5749;
        if (i2 == -1 || (findViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final RectF m5442(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i2 = this.f5750;
        if (i2 == -1 || (findViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5443(boolean z) {
        float[][] fArr = f5739;
        float[][] fArr2 = f5738;
        if (z) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f5757];
        this.f5755 = fArr3[0];
        this.f5754 = fArr3[1];
        int i2 = this.f5756;
        if (i2 < 6) {
            float[] fArr4 = fArr2[i2];
            this.f5745 = fArr4[0];
            this.f5746 = fArr4[1];
        }
    }
}
