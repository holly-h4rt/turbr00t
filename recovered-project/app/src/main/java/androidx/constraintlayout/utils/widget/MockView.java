package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import i.m02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MockView extends View {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f798;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f799;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Rect f800;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f801;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Paint f802;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f803;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Paint f804;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f805;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f806;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f807;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f808;

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f801 = new Paint();
        this.f802 = new Paint();
        this.f804 = new Paint();
        this.f803 = true;
        this.f798 = true;
        this.f799 = null;
        this.f800 = new Rect();
        this.f807 = -16777216;
        this.f808 = -3618616;
        this.f806 = -13487566;
        this.f805 = 4;
        m2183(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f801 = new Paint();
        this.f802 = new Paint();
        this.f804 = new Paint();
        this.f803 = true;
        this.f798 = true;
        this.f799 = null;
        this.f800 = new Rect();
        this.f807 = -16777216;
        this.f808 = -3618616;
        this.f806 = -13487566;
        this.f805 = 4;
        m2183(context, attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f803) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f, f2, this.f801);
            canvas2.drawLine(0.0f, f2, f, 0.0f, this.f801);
            canvas2.drawLine(0.0f, 0.0f, f, 0.0f, this.f801);
            canvas2.drawLine(f, 0.0f, f, f2, this.f801);
            canvas2.drawLine(f, f2, 0.0f, f2, this.f801);
            canvas2.drawLine(0.0f, f2, 0.0f, 0.0f, this.f801);
        } else {
            canvas2 = canvas;
        }
        String str = this.f799;
        if (str == null || !this.f798) {
            return;
        }
        int length = str.length();
        Paint paint = this.f802;
        Rect rect = this.f800;
        paint.getTextBounds(str, 0, length, rect);
        float width2 = (width - rect.width()) / 2.0f;
        float height2 = ((height - rect.height()) / 2.0f) + rect.height();
        rect.offset((int) width2, (int) height2);
        int i2 = rect.left;
        int i3 = this.f805;
        rect.set(i2 - i3, rect.top - i3, rect.right + i3, rect.bottom + i3);
        canvas2.drawRect(rect, this.f804);
        canvas2.drawText(this.f799, width2, height2, paint);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2183(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9283);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.f799 = obtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f803 = obtainStyledAttributes.getBoolean(index, this.f803);
                } else if (index == 0) {
                    this.f807 = obtainStyledAttributes.getColor(index, this.f807);
                } else if (index == 2) {
                    this.f806 = obtainStyledAttributes.getColor(index, this.f806);
                } else if (index == 3) {
                    this.f808 = obtainStyledAttributes.getColor(index, this.f808);
                } else if (index == 5) {
                    this.f798 = obtainStyledAttributes.getBoolean(index, this.f798);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f799 == null) {
            try {
                this.f799 = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        int i3 = this.f807;
        Paint paint = this.f801;
        paint.setColor(i3);
        paint.setAntiAlias(true);
        int i4 = this.f808;
        Paint paint2 = this.f802;
        paint2.setColor(i4);
        paint2.setAntiAlias(true);
        this.f804.setColor(this.f806);
        this.f805 = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f805);
    }
}
