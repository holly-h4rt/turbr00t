package i;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x02 extends View {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f15991;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f15992;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f15993;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f15994;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15995;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f15996;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f15997;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public boolean f15998;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f15999;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public w02 f16000;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public float f16001;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f16002;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public int f16003;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public double f16004;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f16005;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f16006;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f16007;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f16008;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public float f16009;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f16010;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f16011;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f16012;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f16013;

    public x02(Context context) {
        super(context);
        this.f15994 = new Paint();
        this.f15995 = false;
    }

    public yq1 getDisappearAnimator() {
        if (!this.f15995 || !this.f15997) {
            return null;
        }
        yq1 m10174 = yq1.m10174(b7.f3011 ? b7.m3677(this) : this, jz1.m6383("animationRadiusMultiplier", new l71(0.0f, 1.0f), new l71(0.2f, this.f16009), new l71(1.0f, this.f16001)), jz1.m6383("alpha", new l71(0.0f, 1.0f), new l71(1.0f, 0.0f)));
        m10174.m10176(500L);
        m10174.m6475(this.f16000);
        return m10174;
    }

    public yq1 getReappearAnimator() {
        if (!this.f15995 || !this.f15997) {
            return null;
        }
        float f = this.f16001;
        yq1 m10174 = yq1.m10174(b7.f3011 ? b7.m3677(this) : this, jz1.m6383("animationRadiusMultiplier", new l71(0.0f, f), new l71(0.2f, f), new l71(0.84f, this.f16009), new l71(1.0f, 1.0f)), jz1.m6383("alpha", new l71(0.0f, 0.0f), new l71(0.2f, 0.0f), new l71(1.0f, 1.0f)));
        m10174.m10176(625L);
        m10174.m6475(this.f16000);
        return m10174;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.f15995) {
            return;
        }
        if (!this.f15997) {
            this.f16011 = getWidth() / 2;
            this.f16008 = getHeight() / 2;
            int min = (int) (Math.min(this.f16011, r0) * this.f15996);
            this.O = min;
            if (!this.f16005) {
                this.f16008 -= ((int) (min * this.f15991)) / 2;
            }
            this.f15999 = (int) (min * this.f16013);
            this.f15997 = true;
        }
        int i2 = (int) (this.O * this.f16012 * this.f16007);
        this.f16002 = i2;
        int sin = this.f16011 + ((int) (Math.sin(this.f16004) * i2));
        int cos = this.f16008 - ((int) (Math.cos(this.f16004) * this.f16002));
        int i3 = this.f16010;
        Paint paint = this.f15994;
        paint.setAlpha(i3);
        float f = sin;
        float f2 = cos;
        canvas.drawCircle(f, f2, this.f15999, paint);
        if ((this.f16003 % 30 != 0) || this.f15998) {
            paint.setAlpha(255);
            canvas.drawCircle(f, f2, (this.f15999 << 1) / 7, paint);
        } else {
            double d = this.f16002 - this.f15999;
            int sin2 = ((int) (Math.sin(this.f16004) * d)) + this.f16011;
            int cos2 = this.f16008 - ((int) (Math.cos(this.f16004) * d));
            sin = sin2;
            cos = cos2;
        }
        paint.setAlpha(255);
        paint.setStrokeWidth(1.0f);
        canvas.drawLine(this.f16011, this.f16008, sin, cos, paint);
    }

    public void setAnimationRadiusMultiplier(float f) {
        this.f16007 = f;
    }

    public void setTheme(TypedArray typedArray) {
        this.f15994.setColor(typedArray.getColor(0, getResources().getColor(R.color.bpBlue)));
        this.f16010 = typedArray.getInt(9, 51);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9864(FragmentActivity fragmentActivity, boolean z, boolean z2, boolean z3, int i2, boolean z4) {
        if (this.f15995) {
            return;
        }
        Resources resources = fragmentActivity.getResources();
        this.f15994.setAntiAlias(true);
        this.f16005 = z;
        if (z) {
            this.f15996 = Float.parseFloat(resources.getString(R.string.circle_radius_multiplier_24HourMode));
        } else {
            this.f15996 = Float.parseFloat(resources.getString(R.string.circle_radius_multiplier));
            this.f15991 = Float.parseFloat(resources.getString(R.string.ampm_circle_radius_multiplier));
        }
        this.f16006 = z2;
        if (z2) {
            this.f15992 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_inner));
            this.f15993 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_outer));
        } else {
            this.f16012 = Float.parseFloat(resources.getString(R.string.numbers_radius_multiplier_normal));
        }
        this.f16013 = Float.parseFloat(resources.getString(R.string.selection_radius_multiplier));
        this.f16007 = 1.0f;
        this.f16009 = ((z3 ? -1 : 1) * 0.05f) + 1.0f;
        this.f16001 = ((z3 ? 1 : -1) * 0.3f) + 1.0f;
        this.f16000 = new w02(0, this);
        m9866(i2, z4, false);
        this.f15995 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008f, code lost:
    
        if (((int) java.lang.Math.abs(r0 - r9.f16002)) <= ((int) ((1.0f - r9.f16012) * r9.O))) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m9865(float f, float f2, boolean z, Boolean[] boolArr) {
        if (this.f15997) {
            float f3 = f2 - this.f16008;
            float f4 = f - this.f16011;
            double sqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            if (this.f16006) {
                int i2 = this.O;
                float f5 = this.f15992;
                if (z) {
                    boolArr[0] = Boolean.valueOf(((int) Math.abs(sqrt - ((double) ((int) (((float) i2) * f5))))) <= ((int) Math.abs(sqrt - ((double) ((int) (((float) this.O) * this.f15993))))));
                } else {
                    float f6 = i2;
                    int i3 = this.f15999;
                    int i4 = ((int) (f6 * f5)) - i3;
                    float f7 = this.f15993;
                    int i5 = ((int) (f6 * f7)) + i3;
                    int i6 = (int) (((f7 + f5) / 2.0f) * f6);
                    if (sqrt >= i4 && sqrt <= i6) {
                        boolArr[0] = Boolean.TRUE;
                    } else if (sqrt <= i5 && sqrt >= i6) {
                        boolArr[0] = Boolean.FALSE;
                    }
                }
                int asin = (int) ((Math.asin(Math.abs(f2 - this.f16008) / sqrt) * 180.0d) / 3.141592653589793d);
                boolean z2 = f > ((float) this.f16011);
                float f8 = this.f16008;
                return !z2 ? f2 < f8 ? 90 - asin : f2 >= f8 ? asin + 90 : asin : f2 >= f8 ? 270 - asin : f2 < f8 ? asin + 270 : asin;
            }
            if (!z) {
            }
            int asin2 = (int) ((Math.asin(Math.abs(f2 - this.f16008) / sqrt) * 180.0d) / 3.141592653589793d);
            if (f > ((float) this.f16011)) {
            }
            float f82 = this.f16008;
            if (!z2) {
            }
        }
        return -1;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9866(int i2, boolean z, boolean z2) {
        this.f16003 = i2;
        this.f16004 = (i2 * 3.141592653589793d) / 180.0d;
        this.f15998 = z2;
        if (this.f16006) {
            this.f16012 = z ? this.f15992 : this.f15993;
        }
    }
}
