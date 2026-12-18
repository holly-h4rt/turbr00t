package i;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ml0 extends LayerDrawable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f9684;

    public ml0(int i2, Drawable... drawableArr) {
        super(drawableArr);
        this.f9684 = i2;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f9684, 31);
        super.draw(canvas);
        canvas.restore();
    }
}
