package i;

import android.view.View;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i83 extends v73 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Interpolator f7084;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public long f7085;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final b7 f7090;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WeakReference f7091;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f7083 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f7088 = false;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public ei0 f7089 = null;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final a83 f7086 = new a83(this, 1);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ArrayList f7087 = new ArrayList();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final zh1 f7081 = new zh1(this, 27);

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final HashMap f7082 = new HashMap();

    public i83(View view) {
        this.f7091 = new WeakReference(view);
        this.f7090 = b7.m3677(view);
    }

    @Override // i.v73
    /* renamed from: ۦۖ۠ */
    public final v73 mo4784(BaseInterpolator baseInterpolator) {
        this.f7088 = true;
        this.f7084 = baseInterpolator;
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۡ */
    public final v73 mo4785(ei0 ei0Var) {
        this.f7089 = ei0Var;
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۢ */
    public final v73 mo4786() {
        this.f7083 = true;
        this.f7085 = 250L;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0076, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r1v2, types: [i.g83, java.lang.Object] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6078(float f, int i2) {
        float f2;
        a7 a7Var;
        float left;
        float f3;
        b7 b7Var = this.f7090;
        if (i2 == 1) {
            f2 = b7Var.f3020;
        } else if (i2 == 2) {
            f2 = b7Var.f3023;
        } else if (i2 == 4) {
            f2 = b7Var.f3021;
        } else if (i2 == 8) {
            f2 = b7Var.f3019;
        } else if (i2 == 16) {
            f2 = b7Var.f3026;
        } else if (i2 == 32) {
            f2 = b7Var.f3014;
        } else if (i2 == 64) {
            f2 = b7Var.f3025;
        } else if (i2 != 128) {
            if (i2 == 256) {
                View view = (View) b7Var.f3015.get();
                if (view != null) {
                    left = view.getTop();
                    f3 = b7Var.f3023;
                    f2 = f3 + left;
                }
            } else if (i2 == 512) {
                f2 = b7Var.f3017;
            }
            f2 = 0.0f;
        } else {
            View view2 = (View) b7Var.f3015.get();
            if (view2 != null) {
                left = view2.getLeft();
                f3 = b7Var.f3020;
                f2 = f3 + left;
            }
            f2 = 0.0f;
        }
        float f4 = f - f2;
        HashMap hashMap = this.f7082;
        if (hashMap.size() > 0) {
            Iterator it = hashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    a7Var = null;
                    break;
                }
                a7Var = (a7) it.next();
                h83 h83Var = (h83) hashMap.get(a7Var);
                ArrayList arrayList = h83Var.f6516;
                if ((h83Var.f6517 & i2) != 0) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        }
                        if (((g83) arrayList.get(i3)).f5999 == i2) {
                            arrayList.remove(i3);
                            int i4 = h83Var.f6517 & (~i2);
                            h83Var.f6517 = i4;
                            if (i4 == 0) {
                                break;
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            }
            if (a7Var != null) {
                a7Var.mo3347();
            }
        }
        ?? obj = new Object();
        obj.f5999 = i2;
        obj.f5998 = f2;
        obj.f6000 = f4;
        this.f7087.add(obj);
        View view3 = (View) this.f7091.get();
        if (view3 != null) {
            zh1 zh1Var = this.f7081;
            view3.removeCallbacks(zh1Var);
            view3.post(zh1Var);
        }
    }

    @Override // i.v73
    /* renamed from: ۦۖۨ */
    public final v73 mo4788(float f) {
        m6078(f, 4);
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖ۬ */
    public final v73 mo4789(float f) {
        m6078(f, 8);
        return this;
    }
}
