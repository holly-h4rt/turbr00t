package i;

import android.graphics.Canvas;
import android.graphics.drawable.LayerDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sl0 extends LayerDrawable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f13529;

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.rotate(this.f13529, getBounds().centerX(), getBounds().centerY());
        super.draw(canvas);
        canvas.restore();
    }

    public float getRotation() {
        return this.f13529;
    }

    public void setRotation(float f) {
        this.f13529 = f;
        invalidateSelf();
    }
}
