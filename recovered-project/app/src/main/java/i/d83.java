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
public final class d83 extends v73 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Interpolator f4282;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final WeakReference f4289;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long f4290;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f4284 = false;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f4283 = false;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ei0 f4287 = null;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final a83 f4288 = new a83(this, 0);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final ArrayList f4285 = new ArrayList();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final zh1 f4286 = new zh1(this, 26);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final HashMap f4281 = new HashMap();

    public d83(View view) {
        this.f4289 = new WeakReference(view);
    }

    @Override // i.v73
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final v73 mo4784(BaseInterpolator baseInterpolator) {
        this.f4283 = true;
        this.f4282 = baseInterpolator;
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final v73 mo4785(ei0 ei0Var) {
        this.f4287 = ei0Var;
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final v73 mo4786() {
        this.f4284 = true;
        this.f4290 = 250L;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0073, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [i.b83, java.lang.Object] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4787(float f, int i2) {
        float f2;
        HashMap hashMap;
        View view;
        a7 a7Var;
        WeakReference weakReference = this.f4289;
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            if (i2 == 1) {
                f2 = view2.getTranslationX();
            } else if (i2 == 2) {
                f2 = view2.getTranslationY();
            } else if (i2 == 4) {
                f2 = view2.getScaleX();
            } else if (i2 == 8) {
                f2 = view2.getScaleY();
            } else if (i2 == 16) {
                f2 = view2.getRotation();
            } else if (i2 == 32) {
                f2 = view2.getRotationX();
            } else if (i2 == 64) {
                f2 = view2.getRotationY();
            } else if (i2 == 128) {
                f2 = view2.getX();
            } else if (i2 == 256) {
                f2 = view2.getY();
            } else if (i2 == 512) {
                f2 = view2.getAlpha();
            }
            float f3 = f - f2;
            hashMap = this.f4281;
            if (hashMap.size() > 0) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        a7Var = null;
                        break;
                    }
                    a7Var = (a7) it.next();
                    c83 c83Var = (c83) hashMap.get(a7Var);
                    ArrayList arrayList = c83Var.f3605;
                    if ((c83Var.f3606 & i2) != 0) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            if (((b83) arrayList.get(i3)).f3072 == i2) {
                                arrayList.remove(i3);
                                int i4 = c83Var.f3606 & (~i2);
                                c83Var.f3606 = i4;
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
            obj.f3072 = i2;
            obj.f3071 = f2;
            obj.f3073 = f3;
            this.f4285.add(obj);
            view = (View) weakReference.get();
            if (view == null) {
                zh1 zh1Var = this.f4286;
                view.removeCallbacks(zh1Var);
                view.post(zh1Var);
                return;
            }
            return;
        }
        f2 = 0.0f;
        float f32 = f - f2;
        hashMap = this.f4281;
        if (hashMap.size() > 0) {
        }
        ?? obj2 = new Object();
        obj2.f3072 = i2;
        obj2.f3071 = f2;
        obj2.f3073 = f32;
        this.f4285.add(obj2);
        view = (View) weakReference.get();
        if (view == null) {
        }
    }

    @Override // i.v73
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final v73 mo4788(float f) {
        m4787(f, 4);
        return this;
    }

    @Override // i.v73
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final v73 mo4789(float f) {
        m4787(f, 8);
        return this;
    }
}
