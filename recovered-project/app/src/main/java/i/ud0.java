package i;

import androidx.transition.Transition;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ud0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final jl0 f14593;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Object f14595;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f14596;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final sd0 f14589 = new sd0("translationX", 1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final sd0 f14587 = new sd0("translationY", 2);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final sd0 f14588 = new sd0("scaleX", 3);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final sd0 f14591 = new sd0("scaleY", 4);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final sd0 f14590 = new sd0("rotation", 5);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final sd0 f14584 = new sd0("rotationX", 6);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final sd0 f14585 = new sd0("rotationY", 7);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final sd0 f14586 = new sd0("alpha", 0);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f14601 = 0.0f;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f14600 = Float.MAX_VALUE;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f14602 = false;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f14594 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float f14598 = -3.4028235E38f;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public long f14599 = 0;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ArrayList f14597 = new ArrayList();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ArrayList f14592 = new ArrayList();

    public ud0(Object obj, jl0 jl0Var) {
        this.f14595 = obj;
        this.f14593 = jl0Var;
        this.f14596 = (jl0Var == f14590 || jl0Var == f14584 || jl0Var == f14585) ? 0.1f : jl0Var == f14586 ? 0.00390625f : (jl0Var == f14588 || jl0Var == f14591) ? 0.002f : 1.0f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static y6 m9474() {
        ThreadLocal threadLocal = y6.f16569;
        if (threadLocal.get() == null) {
            threadLocal.set(new y6(new yy(1)));
        }
        return (y6) threadLocal.get();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9475(float f) {
        ArrayList arrayList;
        this.f14593.setValue(this.f14595, f);
        int i2 = 0;
        while (true) {
            arrayList = this.f14592;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                ts2 ts2Var = (ts2) arrayList.get(i2);
                float f2 = this.f14600;
                Transition transition = ts2Var.f14240;
                long max = Math.max(-1L, Math.min(transition.getTotalDurationMillis() + 1, Math.round(f2)));
                transition.setCurrentPlayTimeMillis(max, ts2Var.f14241);
                ts2Var.f14241 = max;
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: ۦۖۡ */
    public abstract void mo9156();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9476(float f) {
        if (f > 0.0f) {
            this.f14596 = f;
        } else {
            jk.m6316("Minimum visible change must be positive.");
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9477(boolean z) {
        ArrayList arrayList;
        int i2 = 0;
        this.f14594 = false;
        y6 m9474 = m9474();
        m9474.f16576.remove(this);
        ArrayList arrayList2 = m9474.f16575;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            m9474.f16571 = true;
        }
        this.f14599 = 0L;
        this.f14602 = false;
        while (true) {
            arrayList = this.f14597;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) != null) {
                ((td0) arrayList.get(i2)).onAnimationEnd(this, z, this.f14600, this.f14601);
            }
            i2++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: ۦۖ۫ */
    public abstract void mo9159();
}
