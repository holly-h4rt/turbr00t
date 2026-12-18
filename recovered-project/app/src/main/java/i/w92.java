package i;

import android.graphics.Paint;
import android.graphics.Typeface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w92 implements Cloneable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Paint f15642;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public q72 f15643;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public q72 f15644;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public q82 f15645;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15646;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Paint f15647;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f15648;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f15649;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f15650;

    public w92() {
        Paint paint = new Paint();
        this.f15647 = paint;
        paint.setFlags(385);
        this.f15647.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f15647;
        Typeface typeface = Typeface.DEFAULT;
        paint2.setTypeface(typeface);
        Paint paint3 = new Paint();
        this.f15642 = paint3;
        paint3.setFlags(385);
        this.f15642.setStyle(Paint.Style.STROKE);
        this.f15642.setTypeface(typeface);
        this.f15645 = q82.m8372();
    }

    public final Object clone() {
        try {
            w92 w92Var = (w92) super.clone();
            w92Var.f15645 = (q82) this.f15645.clone();
            w92Var.f15647 = new Paint(this.f15647);
            w92Var.f15642 = new Paint(this.f15642);
            return w92Var;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
}
