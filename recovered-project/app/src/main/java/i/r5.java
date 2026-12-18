package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r5 extends View {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f12732;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f12733;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f12734;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f12735;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12736;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f12737;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12738;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f12739;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f12740;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f12741;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f12742;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f12743;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f12744;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f12745;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f12746;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public String f12747;

    public r5(Context context) {
        super(context);
        this.f12735 = new Paint();
        this.f12741 = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i2;
        int i3;
        if (getWidth() == 0 || !this.f12741) {
            return;
        }
        boolean z = this.f12739;
        Paint paint = this.f12735;
        if (!z) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int min = (int) (Math.min(width, height) * this.f12733);
            this.f12740 = (int) (min * this.f12734);
            paint.setTextSize((r5 * 3) / 4);
            int i4 = this.f12740;
            this.f12742 = (height - (i4 / 2)) + min;
            this.f12744 = (width - min) + i4;
            this.f12745 = (width + min) - i4;
            this.f12739 = true;
        }
        int i5 = this.f12738;
        int i6 = this.O;
        int i7 = 255;
        if (i6 == 0) {
            i2 = i5;
            i5 = this.f12732;
            i3 = 255;
            i7 = this.f12736;
        } else if (i6 == 1) {
            i2 = this.f12732;
            i3 = this.f12736;
        } else {
            i2 = i5;
            i3 = 255;
        }
        int i8 = this.f12743;
        if (i8 == 0) {
            i5 = this.f12732;
            i7 = this.f12736;
        } else if (i8 == 1) {
            i2 = this.f12732;
            i3 = this.f12736;
        }
        paint.setColor(i5);
        paint.setAlpha(i7);
        canvas.drawCircle(this.f12744, this.f12742, this.f12740, paint);
        paint.setColor(i2);
        paint.setAlpha(i3);
        canvas.drawCircle(this.f12745, this.f12742, this.f12740, paint);
        paint.setColor(this.f12737);
        float ascent = this.f12742 - (((int) (paint.ascent() + paint.descent())) / 2);
        canvas.drawText(this.f12746, this.f12744, ascent, paint);
        canvas.drawText(this.f12747, this.f12745, ascent, paint);
    }

    public void setAmOrPm(int i2) {
        this.O = i2;
    }

    public void setAmOrPmPressed(int i2) {
        this.f12743 = i2;
    }

    public void setTheme(TypedArray typedArray) {
        this.f12738 = typedArray.getColor(6, getResources().getColor(R.color.bpWhite));
        this.f12732 = typedArray.getColor(0, getResources().getColor(R.color.bpBlue));
        this.f12737 = typedArray.getColor(8, getResources().getColor(R.color.ampm_text_color));
        this.f12736 = typedArray.getInt(9, 100);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m8762(float f, float f2) {
        if (this.f12739) {
            float f3 = f2 - this.f12742;
            float f4 = f - this.f12744;
            float f5 = (int) (f3 * f3);
            if (((int) Math.sqrt((f4 * f4) + f5)) <= this.f12740) {
                return 0;
            }
            float f6 = f - this.f12745;
            if (((int) Math.sqrt((f6 * f6) + f5)) <= this.f12740) {
                return 1;
            }
        }
        return -1;
    }
}
