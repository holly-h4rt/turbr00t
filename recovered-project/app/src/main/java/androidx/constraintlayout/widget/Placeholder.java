package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import i.m02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Placeholder extends View {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f960;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f961;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f962;

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f960 = -1;
        this.f961 = null;
        this.f962 = 4;
        m2203(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f960 = -1;
        this.f961 = null;
        this.f962 = 4;
        m2203(attributeSet);
    }

    public View getContent() {
        return this.f961;
    }

    public int getEmptyVisibility() {
        return this.f962;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (height / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i2) {
        View findViewById;
        if (this.f960 != i2) {
            View view = this.f961;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.f961.getLayoutParams()).f944 = false;
                this.f961 = null;
            }
            this.f960 = i2;
            if (i2 == -1 || (findViewById = ((View) getParent()).findViewById(i2)) == null) {
                return;
            }
            findViewById.setVisibility(8);
        }
    }

    public void setEmptyVisibility(int i2) {
        this.f962 = i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2203(AttributeSet attributeSet) {
        super.setVisibility(this.f962);
        this.f960 = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9292);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    this.f960 = obtainStyledAttributes.getResourceId(index, this.f960);
                } else if (index == 1) {
                    this.f962 = obtainStyledAttributes.getInt(index, this.f962);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
