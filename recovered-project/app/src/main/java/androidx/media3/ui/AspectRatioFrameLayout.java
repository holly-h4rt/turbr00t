package androidx.media3.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import i.ka;
import i.la;
import i.r02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ int f1224 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final la f1225;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f1226;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f1227;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1227 = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r02.f12644, 0, 0);
            try {
                this.f1227 = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f1225 = new la(this);
    }

    public int getResizeMode() {
        return this.f1227;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r4 > 0.0f) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        r1 = r1 / r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        r2 = r2 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        if (r4 > 0.0f) goto L23;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        float f;
        super.onMeasure(i2, i3);
        if (this.f1226 > 0.0f) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f2 = measuredWidth;
            float f3 = measuredHeight;
            float f4 = (this.f1226 / (f2 / f3)) - 1.0f;
            float abs = Math.abs(f4);
            la laVar = this.f1225;
            if (abs <= 0.01f) {
                if (laVar.f8894) {
                    return;
                }
                laVar.f8894 = true;
                laVar.f8895.post(laVar);
                return;
            }
            int i4 = this.f1227;
            if (i4 == 0) {
                f = this.f1226;
            } else if (i4 == 1) {
                float f5 = f2 / this.f1226;
                measuredHeight = (int) f5;
            } else if (i4 == 2) {
                float f6 = f3 * this.f1226;
                measuredWidth = (int) f6;
            } else if (i4 == 4) {
                f = this.f1226;
            }
            if (!laVar.f8894) {
                laVar.f8894 = true;
                laVar.f8895.post(laVar);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    public void setAspectRatio(float f) {
        if (this.f1226 != f) {
            this.f1226 = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(ka kaVar) {
    }

    public void setResizeMode(int i2) {
        if (this.f1227 != i2) {
            this.f1227 = i2;
            requestLayout();
        }
    }
}
