package i;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kq extends View {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f8496;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f8497;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f8498;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f8499;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f8500;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f8501;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f8502;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f8503;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f8504;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f8505;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f8506;

    public kq(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f8499 = paint;
        Resources resources = context.getResources();
        this.f8502 = resources.getColor(R.color.bpWhite);
        this.f8501 = resources.getColor(R.color.numbers_text_color);
        paint.setAntiAlias(true);
        this.f8498 = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.f8498) {
            return;
        }
        if (!this.f8505) {
            this.f8506 = getWidth() / 2;
            this.f8504 = getHeight() / 2;
            int min = (int) (Math.min(this.f8506, r0) * this.f8496);
            this.f8503 = min;
            if (!this.f8500) {
                this.f8504 -= ((int) (min * this.f8497)) / 2;
            }
            this.f8505 = true;
        }
        int i2 = this.f8502;
        Paint paint = this.f8499;
        paint.setColor(i2);
        canvas.drawCircle(this.f8506, this.f8504, this.f8503, paint);
        paint.setColor(this.f8501);
        canvas.drawCircle(this.f8506, this.f8504, 2.0f, paint);
    }

    public void setTheme(TypedArray typedArray) {
        this.f8502 = typedArray.getColor(6, getResources().getColor(R.color.bpWhite));
        this.f8501 = typedArray.getColor(7, getResources().getColor(R.color.numbers_text_color));
    }
}
