package i;

import android.os.Handler;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class k43 extends a7 {
    public jz1[] O;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f8199;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public HashMap f8206;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public long f8209;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final ThreadLocal f8192 = new ThreadLocal();

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final ml f8193 = new ml(4);

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final ml f8190 = new ml(5);

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final ml f8191 = new ml(6);

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final ml f8194 = new ml(7);

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final ml f8195 = new ml(8);

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final AccelerateDecelerateInterpolator f8188 = new AccelerateDecelerateInterpolator();

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final long f8189 = 10;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f8201 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f8200 = false;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f8196 = 0;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f8197 = 0.0f;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f8198 = false;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f8210 = 0;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f8204 = false;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f8202 = false;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public long f8203 = 300;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public long f8207 = 0;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public Interpolator f8208 = f8188;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public ArrayList f8205 = null;

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.O != null) {
            for (int i2 = 0; i2 < this.O.length; i2++) {
                StringBuilder m5294 = f30.m5294(str, "\n    ");
                m5294.append(this.O[i2].toString());
                str = m5294.toString();
            }
        }
        return str;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void mo6466(float... fArr) {
        if (fArr.length != 0) {
            jz1[] jz1VarArr = this.O;
            if (jz1VarArr == null || jz1VarArr.length == 0) {
                HashMap hashMap = jz1.O;
                jz1 jz1Var = new jz1("");
                jz1Var.mo5960(fArr);
                m6468(jz1Var);
            } else {
                jz1VarArr[0].mo5960(fArr);
            }
            this.f8202 = false;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m6467(Interpolator interpolator) {
        if (interpolator == null) {
            interpolator = new LinearInterpolator();
        }
        this.f8208 = interpolator;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m6468(jz1... jz1VarArr) {
        int length = jz1VarArr.length;
        this.O = jz1VarArr;
        this.f8206 = new HashMap(length);
        for (jz1 jz1Var : jz1VarArr) {
            this.f8206.put(jz1Var.f8061, jz1Var);
        }
        this.f8202 = false;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m6469() {
        ArrayList arrayList;
        ((ArrayList) f8193.get()).remove(this);
        ((ArrayList) f8190.get()).remove(this);
        ((ArrayList) f8191.get()).remove(this);
        this.f8210 = 0;
        if (this.f8204 && (arrayList = this.f2560) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((z6) arrayList2.get(i2)).mo3377(this);
            }
        }
        this.f8204 = false;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void mo6470() {
        if (this.f8202) {
            return;
        }
        int length = this.O.length;
        for (int i2 = 0; i2 < length; i2++) {
            jz1 jz1Var = this.O[i2];
            tv2 tv2Var = jz1Var.f8067;
            if (tv2Var == null) {
                Class cls = jz1Var.f8058;
                tv2Var = cls == Integer.class ? jz1.f8052 : cls == Float.class ? jz1.f8053 : null;
                jz1Var.f8067 = tv2Var;
            }
            if (tv2Var != null) {
                jz1Var.f8059.f9457 = tv2Var;
            }
        }
        this.f8202 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6471(long j) {
        int i2 = this.f8210;
        boolean z = true;
        if (i2 == 0) {
            this.f8210 = 1;
            long j2 = this.f8201;
            if (j2 < 0) {
                this.f8199 = j;
            } else {
                this.f8199 = j - j2;
                this.f8201 = -1L;
            }
            i2 = 1;
        }
        if (i2 != 1 && i2 != 2) {
            return false;
        }
        long j3 = this.f8203;
        float f = j3 > 0 ? ((float) (j - this.f8199)) / ((float) j3) : 1.0f;
        if (f >= 1.0f) {
            if (this.f8196 >= 0) {
                f = Math.min(f, 1.0f);
                if (this.f8200) {
                    f = 1.0f - f;
                }
                mo6476(f);
                return z;
            }
            ArrayList arrayList = this.f2560;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((z6) this.f2560.get(i3)).mo3380(this);
                }
            }
            this.f8196 += (int) f;
            f %= 1.0f;
            this.f8199 += this.f8203;
        }
        z = false;
        if (this.f8200) {
        }
        mo6476(f);
        return z;
    }

    @Override // i.a7
    /* renamed from: ۦۖۛ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k43 mo3349() {
        k43 k43Var = (k43) super.mo3349();
        ArrayList arrayList = this.f8205;
        if (arrayList != null) {
            k43Var.f8205 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                k43Var.f8205.add(arrayList.get(i2));
            }
        }
        k43Var.f8201 = -1L;
        k43Var.f8200 = false;
        k43Var.f8196 = 0;
        k43Var.f8202 = false;
        k43Var.f8210 = 0;
        k43Var.f8198 = false;
        jz1[] jz1VarArr = this.O;
        if (jz1VarArr != null) {
            int length = jz1VarArr.length;
            k43Var.O = new jz1[length];
            k43Var.f8206 = new HashMap(length);
            for (int i3 = 0; i3 < length; i3++) {
                jz1 clone = jz1VarArr[i3].clone();
                k43Var.O[i3] = clone;
                k43Var.f8206.put(clone.f8061, clone);
            }
        }
        return k43Var;
    }

    @Override // i.a7
    /* renamed from: ۦۖۜ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public k43 mo3345(long j) {
        if (j >= 0) {
            this.f8203 = j;
            return this;
        }
        jk.m6316(f30.m5270(j, "Animators cannot have negative duration: "));
        return null;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m6474() {
        this.f8200 = !this.f8200;
        if (this.f8210 != 1) {
            m6477(true);
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f8199 = currentAnimationTimeMillis - (this.f8203 - (currentAnimationTimeMillis - this.f8199));
    }

    @Override // i.a7
    /* renamed from: ۦۖ۠ */
    public final boolean mo3342() {
        return this.f8210 == 1 || this.f8204;
    }

    @Override // i.a7
    /* renamed from: ۦۖۢ */
    public final void mo3344() {
        if (!((ArrayList) f8193.get()).contains(this) && !((ArrayList) f8190.get()).contains(this)) {
            this.f8198 = false;
            m6478();
        } else if (!this.f8202) {
            mo6470();
        }
        mo6476(1.0f);
        m6469();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m6475(j43 j43Var) {
        ArrayList arrayList = this.f8205;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f8205 = arrayList;
        }
        arrayList.add(j43Var);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void mo6476(float f) {
        float interpolation = this.f8208.getInterpolation(f);
        this.f8197 = interpolation;
        int length = this.O.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.O[i2].mo5963(interpolation);
        }
        ArrayList arrayList = this.f8205;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((j43) this.f8205.get(i3)).mo3378(this);
            }
        }
    }

    @Override // i.a7
    /* renamed from: ۦۖۧ */
    public void mo3346() {
        m6477(false);
    }

    @Override // i.a7
    /* renamed from: ۦۖۨ */
    public final void mo3347() {
        ArrayList arrayList;
        if (this.f8210 != 0 || ((ArrayList) f8190.get()).contains(this) || ((ArrayList) f8191.get()).contains(this)) {
            if (this.f8204 && (arrayList = this.f2560) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((z6) it.next()).mo3379(this);
                }
            }
            m6469();
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m6477(boolean z) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.f8200 = z;
        this.f8196 = 0;
        this.f8210 = 0;
        this.f8198 = false;
        ((ArrayList) f8190.get()).add(this);
        long j = 0;
        if (this.f8207 == 0) {
            if (this.f8202 && this.f8210 != 0) {
                j = AnimationUtils.currentAnimationTimeMillis() - this.f8199;
            }
            mo6470();
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (this.f8210 != 1) {
                this.f8201 = j;
                this.f8210 = 2;
            }
            this.f8199 = currentAnimationTimeMillis - j;
            m6471(currentAnimationTimeMillis);
            this.f8210 = 0;
            this.f8204 = true;
            ArrayList arrayList = this.f2560;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((z6) arrayList2.get(i2)).mo3381(this);
                }
            }
        }
        ThreadLocal threadLocal = f8192;
        Handler handler = (i43) threadLocal.get();
        if (handler == null) {
            handler = new Handler();
            threadLocal.set(handler);
        }
        handler.sendEmptyMessage(0);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m6478() {
        ArrayList arrayList;
        mo6470();
        ((ArrayList) f8193.get()).add(this);
        if (this.f8207 <= 0 || (arrayList = this.f2560) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((z6) arrayList2.get(i2)).mo3381(this);
        }
    }
}
