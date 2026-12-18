package i;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ka1 implements View.OnTouchListener {

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final int f8299 = ViewConfiguration.getTapTimeout();
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final float[] f8300;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final float[] f8301;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f8302;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dc f8303;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AccelerateInterpolator f8304;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public zh1 f8305;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final View f8306;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final float[] f8307;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f8308;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final float[] f8309;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f8310;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final ListView f8311;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f8312;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f8313;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f8314;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final float[] f8315;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.dc, java.lang.Object] */
    public ka1(ListView listView) {
        ?? obj = new Object();
        obj.f4332 = Long.MIN_VALUE;
        obj.f4336 = -1L;
        obj.f4333 = 0L;
        this.f8303 = obj;
        this.f8304 = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f8300 = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f8301 = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f8315 = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f8309 = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f8307 = fArr5;
        this.f8306 = listView;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.f8302 = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f8314 = f8299;
        obj.f4339 = 500;
        obj.f4338 = 500;
        this.f8311 = listView;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static float m6487(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 == 3) goto L11;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        if (this.O) {
            int actionMasked = motionEvent.getActionMasked();
            int i3 = 1;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m6489();
            } else {
                this.f8313 = true;
                this.f8308 = false;
            }
            float x = motionEvent.getX();
            float width = view.getWidth();
            View view2 = this.f8306;
            float m6490 = m6490(x, width, view2.getWidth(), 0);
            float m64902 = m6490(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
            dc dcVar = this.f8303;
            dcVar.f4340 = m6490;
            dcVar.f4334 = m64902;
            if (!this.f8310 && m6488()) {
                zh1 zh1Var = this.f8305;
                if (zh1Var == null) {
                    zh1Var = new zh1(this, i3);
                    this.f8305 = zh1Var;
                }
                this.f8310 = true;
                this.f8312 = true;
                if (this.f8308 || (i2 = this.f8314) <= 0) {
                    zh1Var.run();
                } else {
                    long j = i2;
                    u53 u53Var = i63.f7043;
                    view2.postOnAnimationDelayed(zh1Var, j);
                }
                this.f8308 = true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m6488() {
        ListView listView;
        int count;
        float f = this.f8303.f4334;
        int abs = (int) (f / Math.abs(f));
        if (abs == 0 || (count = (listView = this.f8311).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (abs > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (abs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6489() {
        int i2 = 0;
        if (this.f8312) {
            this.f8310 = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        dc dcVar = this.f8303;
        int i3 = (int) (currentAnimationTimeMillis - dcVar.f4332);
        int i4 = dcVar.f4338;
        if (i3 > i4) {
            i2 = i4;
        } else if (i3 >= 0) {
            i2 = i3;
        }
        dcVar.f4335 = i2;
        dcVar.f4337 = dcVar.m4807(currentAnimationTimeMillis);
        dcVar.f4336 = currentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m6490(float f, float f2, float f3, int i2) {
        float f4;
        float interpolation;
        float m6487 = m6487(this.f8300[i2] * f2, 0.0f, this.f8301[i2]);
        float m6491 = m6491(f2 - f, m6487) - m6491(f, m6487);
        AccelerateInterpolator accelerateInterpolator = this.f8304;
        if (m6491 < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-m6491);
        } else {
            if (m6491 <= 0.0f) {
                f4 = 0.0f;
                if (f4 != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.f8315[i2];
                float f6 = this.f8309[i2];
                float f7 = this.f8307[i2];
                float f8 = f5 * f3;
                return f4 > 0.0f ? m6487(f4 * f8, f6, f7) : -m6487((-f4) * f8, f6, f7);
            }
            interpolation = accelerateInterpolator.getInterpolation(m6491);
        }
        f4 = m6487(interpolation, -1.0f, 1.0f);
        if (f4 != 0.0f) {
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float m6491(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i2 = this.f8302;
        if (i2 == 0 || i2 == 1) {
            if (f < f2) {
                return f >= 0.0f ? 1.0f - (f / f2) : (this.f8310 && i2 == 1) ? 1.0f : 0.0f;
            }
            return 0.0f;
        }
        if (i2 != 2 || f >= 0.0f) {
            return 0.0f;
        }
        return f / (-f2);
    }
}
