package i;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o extends GradientDrawable {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Rect f10473;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f10474;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f10475;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Paint f10476;

    public o(int i2, float f, int i3, int i4) {
        Paint paint = new Paint(1);
        this.f10476 = paint;
        this.f10473 = new Rect();
        setColor(i2);
        setShape(0);
        setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        this.f10475 = i3;
        this.f10474 = i4;
        paint.setColor(i3);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        if (Color.alpha(this.f10475) <= 25 || (i2 = this.f10474) <= 0) {
            return;
        }
        copyBounds(this.f10473);
        canvas.drawRect(r1.left, Math.max(r1.top, r1.bottom - i2), r1.right, r1.bottom, this.f10476);
    }
}
