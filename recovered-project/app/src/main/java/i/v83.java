package i;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v83 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final boolean f15063;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ma f15067;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f15068;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f15069;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f15070;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Interpolator f15071;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f15073;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f15074;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final jm1 f15075;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final zf f15066 = new zf(1);

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f15072 = false;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final Rect f15065 = new Rect();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public long f15064 = System.nanoTime();

    public v83(ma maVar, jm1 jm1Var, int i2, int i3, int i4, Interpolator interpolator, int i5, int i6) {
        this.f15063 = false;
        this.f15067 = maVar;
        this.f15075 = jm1Var;
        this.f15068 = i3;
        if (((ArrayList) maVar.f9491) == null) {
            maVar.f9491 = new ArrayList();
        }
        ((ArrayList) maVar.f9491).add(this);
        this.f15071 = interpolator;
        this.f15074 = i5;
        this.f15073 = i6;
        if (i4 == 3) {
            this.f15063 = true;
        }
        this.f15070 = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        m9625();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9624() {
        this.f15072 = true;
        int i2 = this.f15068;
        if (i2 != -1) {
            this.f15070 = i2 == 0 ? Float.MAX_VALUE : 1.0f / i2;
        }
        ((MotionLayout) this.f15067.f9495).invalidate();
        this.f15064 = System.nanoTime();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9625() {
        boolean z = this.f15072;
        int i2 = this.f15073;
        int i3 = this.f15074;
        Interpolator interpolator = this.f15071;
        jm1 jm1Var = this.f15075;
        ma maVar = this.f15067;
        long nanoTime = System.nanoTime();
        long j = nanoTime - this.f15064;
        this.f15064 = nanoTime;
        float f = this.f15069;
        double d = j * 1.0E-6d;
        float f2 = this.f15070;
        if (z) {
            float f3 = f - (((float) d) * f2);
            this.f15069 = f3;
            if (f3 < 0.0f) {
                this.f15069 = 0.0f;
                f3 = 0.0f;
            }
            if (interpolator != null) {
                f3 = interpolator.getInterpolation(f3);
            }
            boolean m6336 = jm1Var.m6336(f3, nanoTime, jm1Var.f7902, this.f15066);
            if (this.f15069 <= 0.0f) {
                if (i3 != -1) {
                    jm1Var.f7902.setTag(i3, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    jm1Var.f7902.setTag(i2, null);
                }
                ((ArrayList) maVar.f9492).add(this);
            }
            if (this.f15069 <= 0.0f && !m6336) {
                return;
            }
        } else {
            float f4 = (((float) d) * f2) + f;
            this.f15069 = f4;
            if (f4 >= 1.0f) {
                this.f15069 = 1.0f;
                f4 = 1.0f;
            }
            if (interpolator != null) {
                f4 = interpolator.getInterpolation(f4);
            }
            boolean m63362 = jm1Var.m6336(f4, nanoTime, jm1Var.f7902, this.f15066);
            if (this.f15069 >= 1.0f) {
                if (i3 != -1) {
                    jm1Var.f7902.setTag(i3, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    jm1Var.f7902.setTag(i2, null);
                }
                if (!this.f15063) {
                    ((ArrayList) maVar.f9492).add(this);
                }
            }
            if (this.f15069 >= 1.0f && !m63362) {
                return;
            }
        }
        ((MotionLayout) maVar.f9495).invalidate();
    }
}
