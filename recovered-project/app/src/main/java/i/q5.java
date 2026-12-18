package i;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q5 extends Drawable {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f12024;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f12025;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Paint f12026;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Bitmap f12027;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Paint f12028 = new Paint();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f12029;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Paint f12030;

    public q5(int i2) {
        this.f12029 = 10;
        Paint paint = new Paint();
        this.f12030 = paint;
        Paint paint2 = new Paint();
        this.f12026 = paint2;
        this.f12029 = i2;
        paint.setColor(-1);
        paint2.setColor(-3421237);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f12027;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f12027, (Rect) null, getBounds(), this.f12028);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int height = rect.height();
        int width = rect.width();
        int i2 = this.f12029;
        this.f12024 = (int) Math.ceil(width / i2);
        this.f12025 = (int) Math.ceil(height / i2);
        if (getBounds().width() <= 0 || getBounds().height() <= 0) {
            return;
        }
        this.f12027 = Bitmap.createBitmap(getBounds().width(), getBounds().height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f12027);
        Rect rect2 = new Rect();
        boolean z = true;
        for (int i3 = 0; i3 <= this.f12025; i3++) {
            boolean z2 = z;
            for (int i4 = 0; i4 <= this.f12024; i4++) {
                int i5 = i3 * i2;
                rect2.top = i5;
                int i6 = i4 * i2;
                rect2.left = i6;
                rect2.bottom = i5 + i2;
                rect2.right = i6 + i2;
                canvas.drawRect(rect2, z2 ? this.f12030 : this.f12026);
                z2 = !z2;
            }
            z = !z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        throw new UnsupportedOperationException("Alpha is not supported by this drawable.");
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException("ColorFilter is not supported by this drawable.");
    }
}
