package i;

import android.util.AndroidRuntimeException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sg2 extends ud0 {

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f13474;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public tg2 f13475;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f13476;

    public sg2(Object obj, jl0 jl0Var) {
        super(obj, jl0Var);
        this.f13475 = null;
        this.f13476 = Float.MAX_VALUE;
        this.f13474 = false;
    }

    @Override // i.ud0
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo9156() {
        String str;
        tg2 tg2Var = this.f13475;
        if (tg2Var != null) {
            double d = (float) tg2Var.f14066;
            if (d <= 3.4028234663852886E38d) {
                float f = this.f14598;
                if (d >= f) {
                    double abs = Math.abs(this.f14596 * 0.75f);
                    tg2Var.f14065 = abs;
                    tg2Var.f14063 = abs * 62.5d;
                    if (!ud0.m9474().m10048()) {
                        throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
                    }
                    boolean z = this.f14594;
                    if (z || z) {
                        return;
                    }
                    this.f14594 = true;
                    if (!this.f14602) {
                        this.f14600 = this.f14593.getValue(this.f14595);
                    }
                    float f2 = this.f14600;
                    if (f2 > Float.MAX_VALUE || f2 < f) {
                        jk.m6316("Starting value need to be in between min value and max value");
                        return;
                    } else {
                        ud0.m9474().m10049(this);
                        return;
                    }
                }
                str = "Final position of the spring cannot be less than the min value.";
            } else {
                str = "Final position of the spring cannot be greater than the max value.";
            }
        } else {
            str = "Incomplete SpringAnimation: Either final position or a spring force needs to be set.";
        }
        jw0.m6358(str);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9157(float f) {
        if (this.f14594) {
            this.f13476 = f;
            return;
        }
        tg2 tg2Var = this.f13475;
        if (tg2Var == null) {
            tg2Var = new tg2(f);
            this.f13475 = tg2Var;
        }
        tg2Var.f14066 = f;
        mo9156();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m9158() {
        if (this.f13475.f14070 <= 0.0d) {
            jw0.m6358("Spring animations can only come to an end when there is damping");
        } else {
            if (!ud0.m9474().m10048()) {
                throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
            }
            if (this.f14594) {
                this.f13474 = true;
            }
        }
    }

    @Override // i.ud0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo9159() {
        if (!ud0.m9474().m10048()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.f14594) {
            m9477(true);
        }
        float f = this.f13476;
        if (f != Float.MAX_VALUE) {
            tg2 tg2Var = this.f13475;
            if (tg2Var == null) {
                this.f13475 = new tg2(f);
            } else {
                tg2Var.f14066 = f;
            }
            this.f13476 = Float.MAX_VALUE;
        }
    }
}
