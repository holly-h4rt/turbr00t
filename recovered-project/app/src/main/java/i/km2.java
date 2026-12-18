package i;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class km2 extends BitmapDrawable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f8473;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Paint f8474;

    public km2(String str, int i2, float f) {
        super(Resources.getSystem(), (Bitmap) null);
        this.f8473 = str;
        Paint paint = new Paint(1);
        this.f8474 = paint;
        paint.setColor(i2);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(f);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        String str = this.f8473;
        int length = str.length();
        float centerX = bounds.centerX();
        float centerY = bounds.centerY();
        Paint paint = this.f8474;
        canvas.drawText((CharSequence) str, 0, length, centerX, centerY - ((paint.ascent() + paint.descent()) / 2.0f), paint);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f8474.getAlpha();
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f8474.setAlpha(i2);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8474.setColorFilter(colorFilter);
    }
}
