package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import i.gm1;
import i.m02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MotionButton extends AppCompatButton {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public RectF f809;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f810;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f811;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ViewOutlineProvider f812;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Path f813;

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f810 = 0.0f;
        this.f811 = Float.NaN;
        m2184(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f810 = 0.0f;
        this.f811 = Float.NaN;
        m2184(context, attributeSet);
    }

    public float getRound() {
        return this.f811;
    }

    public float getRoundPercent() {
        return this.f810;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f811 = f;
            float f2 = this.f810;
            this.f810 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f811 != f;
        this.f811 = f;
        if (f != 0.0f) {
            if (this.f813 == null) {
                this.f813 = new Path();
            }
            if (this.f809 == null) {
                this.f809 = new RectF();
            }
            if (this.f812 == null) {
                gm1 gm1Var = new gm1(this, 1);
                this.f812 = gm1Var;
                setOutlineProvider(gm1Var);
            }
            setClipToOutline(true);
            this.f809.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f813.reset();
            Path path = this.f813;
            RectF rectF = this.f809;
            float f3 = this.f811;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f810 != f;
        this.f810 = f;
        if (f != 0.0f) {
            if (this.f813 == null) {
                this.f813 = new Path();
            }
            if (this.f809 == null) {
                this.f809 = new RectF();
            }
            if (this.f812 == null) {
                gm1 gm1Var = new gm1(this, 0);
                this.f812 = gm1Var;
                setOutlineProvider(gm1Var);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f810) / 2.0f;
            this.f809.set(0.0f, 0.0f, width, height);
            this.f813.reset();
            this.f813.addRoundRect(this.f809, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2184(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9296);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 10) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
