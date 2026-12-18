package i;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.shapes.Shape;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ol0 extends Shape {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ float f10785;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ float f10786;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ float f10787;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ float f10788;

    public ol0(float f, float f2, float f3, float f4) {
        this.f10785 = f;
        this.f10786 = f2;
        this.f10788 = f3;
        this.f10787 = f4;
    }

    @Override // android.graphics.drawable.shapes.Shape
    public final void draw(Canvas canvas, Paint paint) {
        float f = this.f10786;
        float f2 = this.f10788;
        float f3 = f - f2;
        float f4 = this.f10787;
        float f5 = this.f10785;
        float f6 = f + f2;
        canvas.drawRect(f5, f3, f4 - f5, f6, paint);
        float f7 = this.f10785;
        canvas.drawRect(f3, f7, f6, f4 - f7, paint);
    }
}
